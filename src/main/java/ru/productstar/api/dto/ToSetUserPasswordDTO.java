package ru.productstar.api.dto;

import lombok.Data;

@Data
public class ToSetUserPasswordDTO {
    private String username;
    private String password;
}
