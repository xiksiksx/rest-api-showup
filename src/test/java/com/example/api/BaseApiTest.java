package com.example.api;

import com.google.gson.Gson;
import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.Playwright;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.TestInstance;

import java.util.Map;

/**
 * Shared setup: one Playwright instance and one APIRequestContext per test class.
 */
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public abstract class BaseApiTest {

    protected static final Gson GSON = new Gson();

    private Playwright playwright;
    protected APIRequestContext request;

    @BeforeAll
    void setUpApiContext() {
        playwright = Playwright.create();
        request = playwright.request().newContext(new APIRequest.NewContextOptions()
                .setBaseURL(System.getProperty("baseUrl", "https://jsonplaceholder.typicode.com"))
                .setExtraHTTPHeaders(Map.of(
                        "Accept", "application/json",
                        "Content-Type", "application/json; charset=UTF-8")));
    }

    @AfterAll
    void tearDownApiContext() {
        if (request != null) {
            request.dispose();
        }
        if (playwright != null) {
            playwright.close();
        }
    }
}
