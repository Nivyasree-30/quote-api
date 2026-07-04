package com.nivi.quote_api.dto;



import lombok.AllArgsConstructor;
import lombok.Getter;


import java.time.LocalDateTime;
@Getter
@AllArgsConstructor

public class ErrorResponse {

    private LocalDateTime timestamp;
    private int status;
    private String message;
}
