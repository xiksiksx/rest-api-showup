package com.example.api.model;

public class Post {
    public Integer id;
    public Integer userId;
    public String title;
    public String body;

    public Post() {
    }

    public Post(Integer userId, String title, String body) {
        this.userId = userId;
        this.title = title;
        this.body = body;
    }
}
