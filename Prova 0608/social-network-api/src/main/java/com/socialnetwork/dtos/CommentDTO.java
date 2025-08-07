package com.socialnetwork.dtos;

import com.socialnetwork.entities.Comment;
import java.time.LocalDateTime;

public class CommentDTO {

    private Long id;
    private String text;
    private LocalDateTime creationDate;
    private Long authorId;
    private Long postId;

    public CommentDTO() {
    }

    public CommentDTO(Long id, String text, LocalDateTime creationDate, Long authorId, Long postId) {
        this.id = id;
        this.text = text;
        this.creationDate = creationDate;
        this.authorId = authorId;
        this.postId = postId;
    }

    public CommentDTO(Comment entity) {
        this.id = entity.getId();
        this.text = entity.getText();
        this.creationDate = entity.getCreationDate();
        this.authorId = entity.getAuthor().getId();
        this.postId = entity.getPost().getId();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public LocalDateTime getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(LocalDateTime creationDate) {
        this.creationDate = creationDate;
    }

    public Long getAuthorId() {
        return authorId;
    }

    public void setAuthorId(Long authorId) {
        this.authorId = authorId;
    }

    public Long getPostId() {
        return postId;
    }

    public void setPostId(Long postId) {
        this.postId = postId;
    }
}


