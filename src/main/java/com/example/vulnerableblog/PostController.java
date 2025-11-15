package com.example.vulnerableblog;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/posts")
public class PostController {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @GetMapping
    public String listPosts(Model model) {
        String sql = "SELECT id, title, author FROM post ORDER BY id DESC";
        List<Map<String, Object>> posts = jdbcTemplate.queryForList(sql);
        model.addAttribute("posts", posts);
        return "posts";
    }

    @Autowired
    private PostRepository postRepository;

    @GetMapping("/search")
    public String searchPosts(@RequestParam String author, Model model) {
        List<Post> posts = postRepository.findByAuthor(author);
        model.addAttribute("posts", posts);
        model.addAttribute("searchTerm", author);
        return "posts";
    }

    @GetMapping("/{id}")
    public String viewPost(@PathVariable Long id, Model model) {
        String sql = "SELECT * FROM post WHERE id = ?";

        try {
            Map<String, Object> post = jdbcTemplate.queryForMap(sql, id);
            model.addAttribute("post", post);
        } catch (EmptyResultDataAccessException e) {
            model.addAttribute("error", "Post not found");
        } catch (Exception e) {
            model.addAttribute("error", "An error occurred while loading the post");
        }

        return "post_view";
    }
}