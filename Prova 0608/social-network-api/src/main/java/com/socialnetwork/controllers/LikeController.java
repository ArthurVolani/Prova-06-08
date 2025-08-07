package com.socialnetwork.controllers;

import com.socialnetwork.dtos.LikeDTO;
import com.socialnetwork.entities.Like;
import com.socialnetwork.entities.Post;
import com.socialnetwork.entities.User;
import com.socialnetwork.services.LikeService;
import com.socialnetwork.services.PostService;
import com.socialnetwork.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(value = "/curtidas")
public class LikeController {

    @Autowired
    private LikeService likeService;

    @Autowired
    private UserService userService;

    @Autowired
    private PostService postService;

    @PostMapping
    public ResponseEntity<LikeDTO> insert(@RequestBody LikeDTO dto) {
        User user = userService.findById(dto.getUserId()).orElseThrow(() -> new RuntimeException("User not found"));
        Post post = postService.findById(dto.getPostId()).orElseThrow(() -> new RuntimeException("Post not found"));
        Like entity = new Like(null, user, post);
        entity = likeService.save(entity);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(entity.getId()).toUri();
        return ResponseEntity.created(uri).body(new LikeDTO(entity));
    }

    @GetMapping(value = "/postagens/{postId}/curtidas")
    public ResponseEntity<List<LikeDTO>> findLikesByPostId(@PathVariable Long postId) {
        Post post = postService.findById(postId).orElseThrow(() -> new RuntimeException("Post not found"));
        List<Like> likes = post.getLikes().stream().collect(Collectors.toList());
        List<LikeDTO> listDto = likes.stream().map(x -> new LikeDTO(x)).collect(Collectors.toList());
        return ResponseEntity.ok().body(listDto);
    }
}


