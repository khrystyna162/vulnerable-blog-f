package com.example.vulnerableblog;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {

    // This is a secure way to find posts by author.
    // Spring Data JPA will create a parameterized query automatically.
    List<Post> findByAuthor(String author);
}