package com.socialnetwork.dtos;

import com.socialnetwork.entities.Post;
import java.time.LocalDateTime;

public class PostDTO {

    private Long id;
    private String content;
    private LocalDateTime creationDate;
    private Long authorId;

    public PostDTO() {
    }

    public PostDTO(Long id, String content, LocalDateTime creationDate, Long authorId) {
        this.id = id;
        this.content = content;
        this.creationDate = creationDate;
        this.authorId = authorId;
    }

    public PostDTO(Post entity) {
        this.id = entity.getId();
        this.content = entity.getContent();
        this.creationDate = entity.getCreationDate();
        this.authorId = entity.getAuthor().getId();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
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
}


