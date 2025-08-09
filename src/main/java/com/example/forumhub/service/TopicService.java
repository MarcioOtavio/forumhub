package com.example.forumhub.service;

import com.example.forumhub.model.Topic;
import com.example.forumhub.repository.TopicRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TopicService {
    private final TopicRepository repo;
    public TopicService(TopicRepository repo) { this.repo = repo; }

    public List<Topic> listAll() { return repo.findAll(); }
    public Optional<Topic> findById(Long id) { return repo.findById(id); }
    public Topic save(Topic t) { return repo.save(t); }
    public void deleteById(Long id) { repo.deleteById(id); }
}
