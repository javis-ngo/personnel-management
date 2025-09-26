package com.concentrix.hiringdata.model;

import com.concentrix.hiringdata.enums.Role;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "authentication")
@Data
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Builder
public class Account {
    @Id
    String eid;
    @NotNull
    String username;
    @NotNull
    String password;
    @NotNull
    String email;
    LocalDateTime createdAt = LocalDateTime.now();
    LocalDateTime updatedAt = LocalDateTime.now();
    Account createdBy;
    Account updatedBy;
    Boolean isActive;
    Role role;
}
