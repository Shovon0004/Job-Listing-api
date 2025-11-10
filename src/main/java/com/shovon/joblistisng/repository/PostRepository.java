package com.shovon.joblistisng.repository;

import com.shovon.joblistisng.model.Post;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PostRepository extends MongoRepository<Post,String>
{

}