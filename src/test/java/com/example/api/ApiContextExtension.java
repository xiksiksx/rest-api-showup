package com.example.api;

import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.Playwright;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.ParameterContext;
import org.junit.jupiter.api.extension.ParameterResolver;

import java.util.Map;

/**
 * Injects a shared {@link APIRequestContext} into test methods and lifecycle methods.
 * One Playwright instance is created lazily per test run and closed when the run ends.
 */
public class ApiContextExtension implements ParameterResolver {

    private static final ExtensionContext.Namespace NAMESPACE =
            ExtensionContext.Namespace.create(ApiContextExtension.class);

    @Override
    public boolean supportsParameter(ParameterContext parameterContext, ExtensionContext extensionContext) {
        return parameterContext.getParameter().getType() == APIRequestContext.class;
    }

    @Override
    public Object resolveParameter(ParameterContext parameterContext, ExtensionContext extensionContext) {
        return extensionContext.getRoot().getStore(NAMESPACE)
                .getOrComputeIfAbsent(ApiResource.class, key -> new ApiResource(), ApiResource.class)
                .request;
    }

    /** Stored in the root store, so JUnit closes it after all tests have run. */
    private static final class ApiResource implements ExtensionContext.Store.CloseableResource {

        private final Playwright playwright;
        private final APIRequestContext request;

        ApiResource() {
            playwright = Playwright.create();
            request = playwright.request().newContext(new APIRequest.NewContextOptions()
                    .setBaseURL(System.getProperty("baseUrl", "https://jsonplaceholder.typicode.com"))
                    .setExtraHTTPHeaders(Map.of(
                            "Accept", "application/json",
                            "Content-Type", "application/json; charset=UTF-8")));
        }

        @Override
        public void close() {
            request.dispose();
            playwright.close();
        }
    }
}
