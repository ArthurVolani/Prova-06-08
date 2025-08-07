package com.socialnetwork.controllers;

import com.socialnetwork.dtos.PostDTO;
import com.socialnetwork.entities.Post;
import com.socialnetwork.entities.User;
import com.socialnetwork.services.PostService;
import com.socialnetwork.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(value = "/postagens")
public class PostController {

    @Autowired
    private PostService postService;

    @Autowired
    private UserService userService;

    @GetMapping
    public ResponseEntity<List<PostDTO>> findAll() {
        List<Post> list = postService.findAll();
        List<PostDTO> listDto = list.stream().map(x -> new PostDTO(x)).collect(Collectors.toList());
        return ResponseEntity.ok().body(listDto);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<PostDTO> findById(@PathVariable Long id) {
        Post entity = postService.findById(id).orElseThrow(() -> new RuntimeException("Post not found"));
        return ResponseEntity.ok().body(new PostDTO(entity));
    }

    @PostMapping
    public ResponseEntity<PostDTO> insert(@RequestBody PostDTO dto) {
        User author = userService.findById(dto.getAuthorId()).orElseThrow(() -> new RuntimeException("Author not found"));
        Post entity = new Post(null, dto.getContent(), LocalDateTime.now(), author);
        entity = postService.save(entity);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(entity.getId()).toUri();
        return ResponseEntity.created(uri).body(new PostDTO(entity));
    }

    @GetMapping(value = "/usuarios/{userId}/postagens")
    public ResponseEntity<List<PostDTO>> findPostsByUserId(@PathVariable Long userId) {
        User user = userService.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        List<Post> posts = user.getPosts().stream().collect(Collectors.toList());
        List<PostDTO> listDto = posts.stream().map(x -> new PostDTO(x)).collect(Collectors.toList());
        return ResponseEntity.ok().body(listDto);
    }
}


