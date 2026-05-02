package com.impact.lesson18.DTO;

import lombok.Data;

@Data
public class SetEmailRequest {
    private Long userId;
    private String email;
    private Boolean isPrimary;

}
