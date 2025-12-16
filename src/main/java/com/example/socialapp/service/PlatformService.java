package com.example.socialapp.service;

import com.example.socialapp.exception.EntityNotFoundException;
import com.example.socialapp.model.Platform;
import com.example.socialapp.payload.request.PlatformRequest;
import com.example.socialapp.repository.PlatformRepository;
import lombok.AllArgsConstructor;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class PlatformService {

    private final PlatformRepository platformRepository;

    public void createPlatform(Platform platform) {
        platformRepository.save(platform);
    }

    public List<Platform> getAllPlatforms() {
        return platformRepository.findAll();
    }

    public Platform getPlatformById(Integer id) {
        return platformRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Platform not found with id: " + id));
    }

    public Platform getPlatformByName(String name) {
        return platformRepository.findByPlatformName(name)
                .orElseThrow(() -> new EntityNotFoundException("Platform not found with name: " + name));
    }

    public Platform createPlatform(PlatformRequest request) {

        Platform platform = new Platform();

        BeanUtils.copyProperties(request, platform);

        return platformRepository.save(platform);
    }
}
