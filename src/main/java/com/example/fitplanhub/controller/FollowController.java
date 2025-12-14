package com.example.fitplanhub.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.fitplanhub.model.Follow;
import com.example.fitplanhub.repository.FollowRepository;

@RestController
@RequestMapping("/follow")
public class FollowController {

    @Autowired
    private FollowRepository followRepository;

    @PostMapping
    public String followTrainer(@RequestBody Follow follow) {
        followRepository.save(follow);
        return "Trainer followed successfully";
    }
}
