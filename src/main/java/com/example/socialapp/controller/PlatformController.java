package com.example.socialapp.controller;

import com.example.socialapp.model.Platform;
import com.example.socialapp.payload.request.PlatformRequest;
import com.example.socialapp.payload.response.ApiResponse;
import com.example.socialapp.service.PlatformService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/platforms")
@RequiredArgsConstructor
public class PlatformController {

    private final PlatformService platformService;

    @GetMapping("/getAllPlatforms")
    public ResponseEntity<ApiResponse> getAllPlatforms() {

        List<Platform> platforms = platformService.getAllPlatforms();

        return ResponseEntity.ok(new ApiResponse("success", "Platforms fetched successfully", platforms));
    }

    @PostMapping("/createPlatform")
    public ResponseEntity<ApiResponse> createPlatform(@Valid @RequestBody PlatformRequest platformRequest) {

        Platform platform = platformService.createPlatform(platformRequest);

        return ResponseEntity.ok(new ApiResponse("success", "Platform created successfully", platform));
    }

    @GetMapping("/getPlatformById/{id}")
    public ResponseEntity<ApiResponse> getPlatformById(@PathVariable Integer id) {

        Platform platform = platformService.getPlatformById(id);

        return ResponseEntity.ok(new ApiResponse("success", "Platform fetched successfully", platform));
    }
}
