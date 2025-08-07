package com.socialnetwork.controllers;

import com.socialnetwork.dtos.CommentDTO;
import com.socialnetwork.entities.Comment;
import com.socialnetwork.entities.Post;
import com.socialnetwork.entities.User;
import com.socialnetwork.services.CommentService;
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
@RequestMapping(value = "/comentarios")
public class CommentController {

    @Autowired
    private CommentService commentService;

    @Autowired
    private UserService userService;

    @Autowired
    private PostService postService;

    @PostMapping
    public ResponseEntity<CommentDTO> insert(@RequestBody CommentDTO dto) {
        User author = userService.findById(dto.getAuthorId()).orElseThrow(() -> new RuntimeException("Author not found"));
        Post post = postService.findById(dto.getPostId()).orElseThrow(() -> new RuntimeException("Post not found"));
        Comment entity = new Comment(null, dto.getText(), LocalDateTime.now(), author, post);
        entity = commentService.save(entity);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(entity.getId()).toUri();
        return ResponseEntity.created(uri).body(new CommentDTO(entity));
    }

    @GetMapping(value = "/postagens/{postId}/comentarios")
    public ResponseEntity<List<CommentDTO>> findCommentsByPostId(@PathVariable Long postId) {
        Post post = postService.findById(postId).orElseThrow(() -> new RuntimeException("Post not found"));
        List<Comment> comments = post.getComments().stream().collect(Collectors.toList());
        List<CommentDTO> listDto = comments.stream().map(x -> new CommentDTO(x)).collect(Collectors.toList());
        return ResponseEntity.ok().body(listDto);
    }
}


