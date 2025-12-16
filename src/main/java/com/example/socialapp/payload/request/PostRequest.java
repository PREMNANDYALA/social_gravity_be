package com.example.socialapp.payload.request;

import com.example.socialapp.model.Status;

import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class PostRequest {

    private Long userId;

    private String title;

    @NotBlank(message = "Content is required")
    private String content;

    private LocalDateTime scheduledDateTime;

    private Status status;
}
