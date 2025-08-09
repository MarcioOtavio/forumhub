package com.example.forumhub.controller;

import com.example.forumhub.model.Topic;
import java.util.Map;
import com.example.forumhub.model.User;
import com.example.forumhub.repository.UserRepository;
import com.example.forumhub.service.TopicService;
import jakarta.validation.Valid;
import lombok.Data;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicController {
    private final TopicService topicService;
    private final UserRepository userRepository;

    public TopicController(TopicService topicService, UserRepository userRepository) {
        this.topicService = topicService;
        this.userRepository = userRepository;
    }

    @GetMapping
    public List<Topic> all() {
        return topicService.listAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Topic> getOne(@PathVariable Long id) {
        return topicService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody @Valid TopicDto dto, @AuthenticationPrincipal org.springframework.security.core.userdetails.User principal) {
        var user = userRepository.findByUsername(principal.getUsername()).orElseThrow();
        Topic t = new Topic();
        t.setTitle(dto.getTitle());
        t.setMessage(dto.getMessage());
        t.setCourseName(dto.getCourseName());
        t.setCreatedAt(LocalDateTime.now());
        t.setAuthor(user);
        topicService.save(t);
        return ResponseEntity.ok(t);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody @Valid TopicDto dto, @AuthenticationPrincipal org.springframework.security.core.userdetails.User principal) {
        var maybe = topicService.findById(id);
        if (maybe.isEmpty()) return ResponseEntity.notFound().build();
        var topic = maybe.get();
        if (!topic.getAuthor().getUsername().equals(principal.getUsername())) {
            return ResponseEntity.status(403).body("only the author can update this topic");
        }
        topic.setTitle(dto.getTitle());
        topic.setMessage(dto.getMessage());
        topic.setCourseName(dto.getCourseName());
        topicService.save(topic);
        return ResponseEntity.ok(topic);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id, @AuthenticationPrincipal org.springframework.security.core.userdetails.User principal) {
        var maybe = topicService.findById(id);
        if (maybe.isEmpty()) return ResponseEntity.notFound().build();
        var topic = maybe.get();
        if (!topic.getAuthor().getUsername().equals(principal.getUsername())) {
            return ResponseEntity.status(403).body("only the author can delete this topic");
        }
        topicService.deleteById(id);
        return ResponseEntity.ok(Map.of("message","deleted"));
    }

    @Data
    public static class TopicDto {
        private String title;
        private String message;
        private String courseName;
    }
}
