package com.ra.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder

public class CustomerDtoLogin {
    @NotBlank(message = "Email can not blank")
    @Email(message = "Email not invaild")
    private String email;
    @NotBlank(message = "password can not blank")
    private String password;
}
