# rest-api-showup

REST API tests in Java (Maven + JUnit 5) using Playwright's `APIRequestContext`.
By default the tests run against https://jsonplaceholder.typicode.com.

## Running

```
mvn test
mvn test -DbaseUrl=http://localhost:8080   # another API
```

Browsers are not downloaded (`PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD=1` is set in surefire), since API tests don't need them.

## Structure

- `ApiContextExtension` is a JUnit 5 extension that creates one Playwright instance and `APIRequestContext` (base URL, headers) for the whole run and closes them at the end. Test methods get the context as an `APIRequestContext request` parameter.
- `PostsApiTest` has example GET, POST, PUT and DELETE tests, plus a 404 case. It uses `@ExtendWith(ApiContextExtension.class)` and does not extend a base class.
- `Json` holds the shared Gson instance.
- `model/Post` is a POJO that Gson serializes to and from JSON.
