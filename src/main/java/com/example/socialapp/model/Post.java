package com.example.socialapp.model;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@EqualsAndHashCode(callSuper = true)
@Table(name = "posts")
public class Post extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(columnDefinition = "TEXT")
    private String content;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    private LocalDateTime scheduledDateTime;

    @Enumerated(EnumType.STRING)
    private Status status;

    @EqualsAndHashCode.Exclude
    @OneToMany(mappedBy = "post", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PostMedia> postMedia;

    @PrePersist
    protected void onCreate() {
        if (status == null) {
            status = Status.DRAFT;
        }
    }

    public Post() {
    }

    public Post(Long id, String title, String content, User user, LocalDateTime scheduledDateTime, Status status,
            List<PostMedia> postMedia) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.user = user;
        this.scheduledDateTime = scheduledDateTime;
        this.status = status;
        this.postMedia = postMedia;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public LocalDateTime getScheduledDateTime() {
        return scheduledDateTime;
    }

    public void setScheduledDateTime(LocalDateTime scheduledDateTime) {
        this.scheduledDateTime = scheduledDateTime;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public List<PostMedia> getPostMedia() {
        return postMedia;
    }

    public void setPostMedia(List<PostMedia> postMedia) {
        this.postMedia = postMedia;
    }

}
