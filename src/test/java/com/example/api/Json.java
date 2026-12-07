package com.example.api;

import com.google.gson.Gson;

/** Shared Gson instance for (de)serializing request and response bodies. */
public final class Json {

    public static final Gson GSON = new Gson();

    private Json() {
    }
}
