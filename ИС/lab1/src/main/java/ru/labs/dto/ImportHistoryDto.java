package ru.labs.dto;

import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ImportHistoryDto {
    private Long id;
    private String status;
    private Integer addedCount;
    private String username;
    private LocalDateTime createdAt;
}
