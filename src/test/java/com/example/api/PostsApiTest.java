package com.example.api;

import com.example.api.model.Post;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.options.RequestOptions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static com.example.api.Json.GSON;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(ApiContextExtension.class)
class PostsApiTest {

    @Test
    @DisplayName("GET /posts returns a list of posts")
    void getAllPosts(APIRequestContext request) {
        APIResponse response = request.get("/posts");

        assertThat(response).isOK();
        Post[] posts = GSON.fromJson(response.text(), Post[].class);
        assertEquals(100, posts.length);
    }

    @Test
    @DisplayName("GET /posts/{id} returns a single post")
    void getPostById(APIRequestContext request) {
        APIResponse response = request.get("/posts/1");

        assertThat(response).isOK();
        assertTrue(response.headers().get("content-type").contains("application/json"));
        Post post = GSON.fromJson(response.text(), Post.class);
        assertEquals(1, post.id);
        assertEquals(1, post.userId);
        assertNotNull(post.title);
    }

    @Test
    @DisplayName("GET /posts?userId= filters by user")
    void getPostsByUser(APIRequestContext request) {
        APIResponse response = request.get("/posts",
                RequestOptions.create().setQueryParam("userId", 2));

        assertThat(response).isOK();
        Post[] posts = GSON.fromJson(response.text(), Post[].class);
        assertTrue(posts.length > 0);
        for (Post post : posts) {
            assertEquals(2, post.userId);
        }
    }

    @Test
    @DisplayName("GET /posts/{id} for a missing post returns 404")
    void getMissingPost(APIRequestContext request) {
        APIResponse response = request.get("/posts/99999");

        assertEquals(404, response.status());
    }

    @Test
    @DisplayName("POST /posts creates a post")
    void createPost(APIRequestContext request) {
        Post newPost = new Post(1, "Playwright title", "Playwright body");

        APIResponse response = request.post("/posts",
                RequestOptions.create().setData(GSON.toJson(newPost)));

        assertEquals(201, response.status());
        Post created = GSON.fromJson(response.text(), Post.class);
        assertNotNull(created.id);
        assertEquals(newPost.title, created.title);
        assertEquals(newPost.body, created.body);
        assertEquals(newPost.userId, created.userId);
    }

    @Test
    @DisplayName("PUT /posts/{id} updates a post")
    void updatePost(APIRequestContext request) {
        Post update = new Post(1, "Updated title", "Updated body");
        update.id = 1;

        APIResponse response = request.put("/posts/1",
                RequestOptions.create().setData(GSON.toJson(update)));

        assertThat(response).isOK();
        Post updated = GSON.fromJson(response.text(), Post.class);
        assertEquals("Updated title", updated.title);
    }

    @Test
    @DisplayName("DELETE /posts/{id} deletes a post")
    void deletePost(APIRequestContext request) {
        APIResponse response = request.delete("/posts/1");

        assertThat(response).isOK();
    }
}
