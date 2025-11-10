package com.shovon.joblistisng.controller;

import com.shovon.joblistisng.model.Post;
import com.shovon.joblistisng.repository.PostRepository;
import com.shovon.joblistisng.repository.SearchRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

public class PostController {
    @Autowired
    PostRepository repo;
    @Autowired
    SearchRepository srepo;




    @GetMapping("/allPosts")
    @CrossOrigin
    public List<Post> getAllPosts()
    {
        return repo.findAll();
    }
    @GetMapping("/posts/{text}")
    @CrossOrigin
    public List<Post> search(@PathVariable String text)
    {
        return srepo.findByText(text);
    }
    @PostMapping("/allPosts")
    @CrossOrigin
    public void getAllPosts(@RequestBody Post post)
    {
        repo.save(post);
    }

}
