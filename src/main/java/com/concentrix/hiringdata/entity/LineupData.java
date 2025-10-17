package com.concentrix.hiringdata.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Builder
@Table(name = "lineup_data")
public class LineupData {
    @Id
    @Column(name = "national_id")
    String nationalId;
    String fullName;
    String phone;
    String email;
    String gender;
    String maritalStatus;
    LocalDate dob;
    String permanentAddress;
    String educationLevel;
    @Column(columnDefinition = "TEXT")
    String workExperience;
    String recruitmentSource; // Nguồn ứng tuyển
    String attachedCv; // CV đính kèm (Không bắt buộc)
    String referrerEmployeeNameCode; // Tên - Mã nhân sự giới thiệu ( áp dụng cho nguồn Concentrix)
    String project; // Project
    String position; // Vị trí
    LocalDate identityCardIssueDate; // Ngày cấp CMND/CCCD
    String temporaryResidenceAddress; // Địa chỉ tạm trú
    String identityCardIssuePlace; // Nơi cấp CCCD/CMND
    String oldIdentityCardNumber; // Số CMND Cũ (Nếu Có)
    String placeOfBirth; // Nơi sinh
    String ethnicity; // Dân tộc
    String socialInsuranceNumber; // Số Bảo Hiểm Xã Hội
    String taxIdentificationNumber; // Mã số thuế
    String preferredHealthInsuranceHospital; // Bệnh viện muốn đăng ký BHYT
    String bankAccountNumber; // Số tài khoản ngân hàng nhận lương
    String bankName; // Tên ngân hàng
    String bankBranchName; // Tên Chi nhánh Ngân Hàng
    String householdHeadName; // Họ và tên chủ hộ
    String householdHeadGender; // Giới tính chủ hộ
    LocalDate householdHeadDob; // Ngày sinh của chủ hộ
    String householdHeadBirthCertificateIssuePlace; // Nơi cấp giấy khai sinh của chủ hộ
    String householdHeadIdentityCardNumber; // Số CMND của chủ hộ
    String relationshipToHouseholdHead; // Mối quan hệ giữa chủ hộ và bạn
    String emergencyContactPhone; // Số điện thoại người liên hệ trong trường hợp khẩn cấp
    String identityCardFrontImage; // Hình ảnh CMND/CCCD mặt trước
    String identityCardBackImage; // Hình ảnh CMND/CCCD mặt sau
    String identityQrImage; // Hình ảnh QR định danh ( trên CCCD)
    String diplomaImage; // Hình ảnh bằng cấp (THPT trở lên) - Mặt thể hiện thông tin tên ứng viên, hình chụp bản gốc hoặc giấy chứng nhận tốt nghiệp tạm thời còn hiệu lực.
    String graduatedSchoolName; // Tên trường THPT/Trung Cấp/Cao Đẳng/Đại Học đã tốt nghiệp
    String educationPeriod; // Thời gian bắt đầu và kết thúc khóa học THPT/Trung Cấp/Cao Đẳng/Đại Học đã tốt nghiệp (Tương ứng với bằng cấp bạn đã upload). *
    String japaneseKoreanProficiency; // Trình Độ Tiếng Nhật/Hàn
    LocalDate submittedAt; // Submitted At (UTC)
    String graduatedSchoolNameRequired; // Tên trường THPT/Trung Cấp/Cao Đẳng/Đại Học đã tốt nghiệp *
    String japaneseKoreanCertificate; // Chứng chỉ Tiếng Nhật/Hàn
}
