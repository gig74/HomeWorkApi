package ru.productstar.api.dto;

import lombok.Data;

@Data
public class IsAdminDTO {
    private String username;
    private Boolean isAdmin;
}
