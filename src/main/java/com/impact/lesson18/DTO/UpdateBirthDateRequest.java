package com.impact.lesson18.DTO;

import lombok.Data;

import java.time.LocalDate;

@Data
public class UpdateBirthDateRequest {
    private LocalDate birthDate;
}
