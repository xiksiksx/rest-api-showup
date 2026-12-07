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

- `BaseApiTest` creates Playwright and the `APIRequestContext` (base URL, headers) and closes them after the tests.
- `PostsApiTest` has example GET, POST, PUT and DELETE tests, plus a 404 case.
- `model/Post` is a POJO that Gson serializes to and from JSON.
