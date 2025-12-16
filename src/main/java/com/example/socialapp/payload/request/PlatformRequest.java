package com.example.socialapp.payload.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PlatformRequest {

    @NotBlank(message = "Platform name cannot be blank")
    private String platformName;

}
