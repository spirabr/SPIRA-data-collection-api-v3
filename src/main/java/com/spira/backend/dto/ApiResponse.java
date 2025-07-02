package com.spira.backend.dto;

public record ApiResponse<T>(boolean success, String message, T data) {
}
