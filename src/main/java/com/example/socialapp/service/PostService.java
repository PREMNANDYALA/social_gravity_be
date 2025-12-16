package com.example.socialapp.service;

import com.example.socialapp.exception.EntityNotFoundException;
import com.example.socialapp.model.Post;
import com.example.socialapp.model.User;
import com.example.socialapp.payload.request.PostRequest;
import com.example.socialapp.repository.PostRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;

    private final UserService userService;

    public Post createPost(PostRequest postRequest) {

        User user = userService.getUserById(postRequest.getUserId());

        Post post = new Post();

        BeanUtils.copyProperties(postRequest, post);

        post.setUser(user);

        return postRepository.save(post);
    }

    public List<Post> getUserPosts(Long userId) {

        return postRepository.findByUserId(userId);
    }

    public Post getPostById(Long postId) {

        return postRepository.findById(postId)
                .orElseThrow(() -> new EntityNotFoundException("Post not found"));
    }
}
