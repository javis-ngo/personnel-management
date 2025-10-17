package com.concentrix.hiringdata.utils;

import lombok.experimental.UtilityClass;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.NumberToTextConverter;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

@UtilityClass
@Slf4j
public class ExcelUtil {
    public static String getStringCellValue(Row row, int columnIndex) {
        Cell cell = row.getCell(columnIndex, Row.MissingCellPolicy.RETURN_BLANK_AS_NULL);
        if (cell == null) return null;

        CellType cellType = cell.getCellType();
        switch (cellType) {
            case STRING:
                String s = cell.getStringCellValue();
                if (s == null) return null;
                s = s.trim();
                return s.isEmpty() ? null : s;
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getLocalDateTimeCellValue().toString(); // Xử lý nếu là ngày
                } else {
                    // Trả về chuỗi số không ở dạng khoa học (E-notation)
                    return NumberToTextConverter.toText(cell.getNumericCellValue());
                }
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            case FORMULA:
                CellType cachedType = cell.getCachedFormulaResultType();
                if (cachedType == CellType.STRING) {
                    String fs = cell.getStringCellValue();
                    if (fs == null) return null;
                    fs = fs.trim();
                    return fs.isEmpty() ? null : fs;
                } else if (cachedType == CellType.NUMERIC) {
                    if (DateUtil.isCellDateFormatted(cell)) {
                        return cell.getLocalDateTimeCellValue().toString();
                    }
                    return NumberToTextConverter.toText(cell.getNumericCellValue());
                } else if (cachedType == CellType.BOOLEAN) {
                    return String.valueOf(cell.getBooleanCellValue());
                }
                return null;
            default:
                return null;
        }
    }

    public static final DateTimeFormatter[] DATE_FORMATTERS = new DateTimeFormatter[] {
            DateTimeFormatter.ISO_LOCAL_DATE,                 // yyyy-MM-dd
            DateTimeFormatter.ofPattern("dd/MM/yyyy"),       // 31/12/2024
            DateTimeFormatter.ofPattern("MM/dd/yyyy"),       // 12/31/2024
            DateTimeFormatter.ofPattern("dd-MM-yyyy"),       // 31-12-2024
            DateTimeFormatter.ofPattern("MM-dd-yyyy")        // 12-31-2024
    };

    public static LocalDate getLocalDateCellValue(Row row, int columnIndex) {
        Cell cell = row.getCell(columnIndex, Row.MissingCellPolicy.RETURN_BLANK_AS_NULL);
        if (cell == null) return null;

        CellType cellType = cell.getCellType();
        switch (cellType) {
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getLocalDateTimeCellValue().toLocalDate();
                } else {
                    try {
                        return DateUtil.getLocalDateTime(cell.getNumericCellValue()).toLocalDate();
                    } catch (Exception ignore) {
                        return null;
                    }
                }
            case STRING:
                String text = cell.getStringCellValue();
                if (text == null) return null;
                text = text.trim();
                if (text.isEmpty()) return null;
                return parseDateString(text);
            case FORMULA:
                CellType cachedType = cell.getCachedFormulaResultType();
                if (cachedType == CellType.NUMERIC) {
                    if (DateUtil.isCellDateFormatted(cell)) {
                        return cell.getLocalDateTimeCellValue().toLocalDate();
                    }
                    try {
                        return DateUtil.getLocalDateTime(cell.getNumericCellValue()).toLocalDate();
                    } catch (Exception ignore) {
                        return null;
                    }
                } else if (cachedType == CellType.STRING) {
                    String formulaText = cell.getStringCellValue();
                    if (formulaText == null) return null;
                    formulaText = formulaText.trim();
                    if (formulaText.isEmpty()) return null;
                    return parseDateString(formulaText);
                }
                return null;
            default:
                return null;
        }
    }

    public static LocalDate parseDateString(String text) {
        String normalized = text.replace('\n', ' ').trim();
        for (DateTimeFormatter formatter : DATE_FORMATTERS) {
            try {
                return LocalDate.parse(normalized, formatter);
            } catch (DateTimeParseException ignore) {
            }
        }
        try {
            DateTimeFormatter fallback = DateTimeFormatter.ofPattern("yyyyMMdd");
            return LocalDate.parse(normalized, fallback);
        } catch (DateTimeParseException ignore) {
            return null;
        }
    }

    public static Double getDoubleCellValue(Row row, int columnIndex) {
        Cell cell = row.getCell(columnIndex, Row.MissingCellPolicy.RETURN_BLANK_AS_NULL);
        if (cell == null) return null;

        CellType cellType = cell.getCellType();
        switch (cellType) {
            case NUMERIC:
                return cell.getNumericCellValue();
            case STRING:
                String stringValue = cell.getStringCellValue();
                if (stringValue == null || stringValue.trim().isEmpty()) return null;
                try {
                    return Double.parseDouble(stringValue.trim());
                } catch (NumberFormatException e) {
                    log.warn("Cannot parse double value: {}", stringValue);
                    return null;
                }
            case FORMULA:
                CellType cachedType = cell.getCachedFormulaResultType();
                if (cachedType == CellType.NUMERIC) {
                    return cell.getNumericCellValue();
                } else if (cachedType == CellType.STRING) {
                    String formulaString = cell.getStringCellValue();
                    if (formulaString == null || formulaString.trim().isEmpty()) return null;
                    try {
                        return Double.parseDouble(formulaString.trim());
                    } catch (NumberFormatException e) {
                        log.warn("Cannot parse double value from formula: {}", formulaString);
                        return null;
                    }
                }
                return null;
            default:
                return null;
        }
    }

    public static boolean isRowEmpty(Row row, int lastColumnIndexInclusive) {
        if (row == null) return true;
        for (int i = 0; i <= lastColumnIndexInclusive; i++) {
            Cell cell = row.getCell(i, Row.MissingCellPolicy.RETURN_BLANK_AS_NULL);
            if (cell == null) continue;

            CellType type = cell.getCellType();
            switch (type) {
                case STRING:
                    String s = cell.getStringCellValue();
                    if (s != null && !s.trim().isEmpty()) return false;
                    break;
                case NUMERIC:
                    return false; // có giá trị số hoặc ngày => không trống
                case BOOLEAN:
                    return false;
                case FORMULA:
                    CellType cached = cell.getCachedFormulaResultType();
                    if (cached == CellType.STRING) {
                        String fs = cell.getStringCellValue();
                        if (fs != null && !fs.trim().isEmpty()) return false;
                    } else {
                        return false; // numeric/boolean/error => không trống
                    }
                    break;
                case ERROR:
                    return false;
                case BLANK:
                default:
                    break;
            }
        }
        return true;
    }
}
