# rest-api-showup

Testy REST API w Javie (Maven + JUnit 5) z użyciem Playwright `APIRequestContext`.
Domyślnie testowane jest https://jsonplaceholder.typicode.com.

## Uruchomienie

```
mvn test
mvn test -DbaseUrl=http://localhost:8080   # inne API
```

Przeglądarki nie są pobierane (`PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD=1` w surefire) — do testów API nie są potrzebne.

## Struktura

- `BaseApiTest` – tworzy Playwright i `APIRequestContext` (base URL, nagłówki), zamyka je po testach
- `PostsApiTest` – przykładowe testy GET / POST / PUT / DELETE oraz 404
- `model/Post` – POJO do (de)serializacji JSON przez Gson
