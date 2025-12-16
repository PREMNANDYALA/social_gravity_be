package com.example.socialapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "post_publication_details")
public class PostPublicationDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long publicationId;

    @ManyToOne
    @JoinColumn(name = "post_id")
    private Post post;

    @ManyToOne
    @JoinColumn(name = "social_connection_id")
    private SocialConnection socialConnection;

    @Enumerated(EnumType.STRING)
    private Status publicationStatus;

    public PostPublicationDetails() {
    }

    public PostPublicationDetails(Long publicationId, Post post, SocialConnection socialConnection,
            Status publicationStatus) {
        this.publicationId = publicationId;
        this.post = post;
        this.socialConnection = socialConnection;
        this.publicationStatus = publicationStatus;
    }

    public Long getPublicationId() {
        return publicationId;
    }

    public void setPublicationId(Long publicationId) {
        this.publicationId = publicationId;
    }

    public Post getPost() {
        return post;
    }

    public void setPost(Post post) {
        this.post = post;
    }

    public SocialConnection getSocialConnection() {
        return socialConnection;
    }

    public void setSocialConnection(SocialConnection socialConnection) {
        this.socialConnection = socialConnection;
    }

    public Status getPublicationStatus() {
        return publicationStatus;
    }

    public void setPublicationStatus(Status publicationStatus) {
        this.publicationStatus = publicationStatus;
    }

}
