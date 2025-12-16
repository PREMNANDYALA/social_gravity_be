package com.example.socialapp.controller;

import com.example.socialapp.model.Post;
import com.example.socialapp.payload.request.PostRequest;
import com.example.socialapp.payload.response.ApiResponse;
import com.example.socialapp.service.PostService;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/posts")
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @PostMapping("/createPost")
    @Operation(summary = "Create post", description = "Create post")
    public ResponseEntity<ApiResponse> createPost(@RequestBody @Valid PostRequest postRequest) {

        Post post = postService.createPost(postRequest);

        return ResponseEntity.ok(new ApiResponse("success", "Post created successfully", post));
    }

    @GetMapping("/getUserPosts/{userId}")
    @Operation(summary = "Get user posts", description = "Get user posts")
    public ResponseEntity<ApiResponse> getUserPosts(@PathVariable Long userId) {

        List<Post> posts = postService.getUserPosts(userId);

        return ResponseEntity.ok(new ApiResponse("success", "Posts fetched successfully", posts));
    }

    @GetMapping("/getPostById/{postId}")
    @Operation(summary = "Get post by id", description = "Get post by id")
    public ResponseEntity<ApiResponse> getPostById(@PathVariable Long postId) {

        Post post = postService.getPostById(postId);

        return ResponseEntity.ok(new ApiResponse("success", "Post fetched successfully", post));
    }
}
