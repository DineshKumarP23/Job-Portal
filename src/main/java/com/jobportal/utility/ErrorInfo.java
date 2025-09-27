package com.jobportal.utility;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class ErrorInfo {
    private String errorMessage;
    private Integer errorCode;
    private LocalDateTime timeStamp;

    public ErrorInfo(String message, int value, LocalDateTime now) {
        this.errorMessage = message;
        this.errorCode = value;
        this.timeStamp = now;
    }
}
