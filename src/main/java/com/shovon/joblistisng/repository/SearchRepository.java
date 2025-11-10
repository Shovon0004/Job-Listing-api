package com.shovon.joblistisng.repository;

import com.shovon.joblistisng.model.Post;

import java.util.List;

public interface SearchRepository {
    List<Post> findByText(String text);
}
