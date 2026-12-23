# Author History

A Spring Boot REST API that retrieves an author's profile information and article history from the HackerRank JSON Mock API.

The application exposes a single endpoint, `GET /author/history`, which accepts an author username and an optional page number. It returns a JSON array containing the titles of the author's articles.

## Features

- Looks up author information using the HackerRank `article_users` API.
- Retrieves articles using the HackerRank `articles` API.
- Supports retrieving a specific article page or all available pages.
- Uses an article's `title` when available, falling back to `story_title`.
- Skips article records that do not contain either a non-empty title or story title.
- Uses Spring's `RestClient` for outbound HTTP requests.

## Technology Stack

| Technology | Version / Details |
|---|---|
| Java | 25 |
| Spring Boot | 4.2.1 |
| Apache Maven | Maven build |
| Spring Web | REST controller and HTTP support |
| Spring REST Client | Outbound HTTP requests |
| Jackson | JSON deserialization through Spring Boot |

## Prerequisites

- JDK 25
- Apache Maven (or the included Maven Wrapper, if configured in your environment)
- Network access to `jsonmock.hackerrank.com`

Check your installed versions:

```bash
java -version
mvn -version
```

## Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/jamesmain/author-history.git
cd author-history
```

### 2. Build the application

```bash
mvn clean package
```

### 3. Run the application

Run using the Spring Boot Maven plugin:

```bash
mvn spring-boot:run
```

Or run the packaged application:

```bash
java -jar target/author-history-1.0.0-SNAPSHOT.jar
```

By default, Spring Boot starts the application on port `8080`.

## API

### Get an author's article history

**Endpoint**

```http
GET /author/history
```

**Query parameters**

| Parameter | Required | Description |
|---|---|---|
| `author` | Yes | HackerRank article author's username. |
| `page` | No | Article page to retrieve. When omitted, the service retrieves all available article pages. |

**Example: retrieve all article pages**

```bash
curl --get "http://localhost:8080/author/history" \
  --data-urlencode "author=<author-username>"
```

**Example: retrieve a specific page**

```bash
curl --get "http://localhost:8080/author/history" \
  --data-urlencode "author=<author-username>" \
  --data-urlencode "page=1"
```

**Response**

The endpoint returns a JSON array of strings. Each string is an article title, using `story_title` as a fallback when `title` is null or empty.

```json
[
  "Article title",
  "Another article title"
]
```

The example values above illustrate the response shape; actual results depend on the author data returned by the upstream API.

## How It Works

The request is handled through the following components:

1. **`AuthorHistoryController`** receives `GET /author/history` and passes the `author` and optional `page` parameters to the service.
2. **`AuthorHistoryService`** retrieves the author's profile and extracts the `about` field. If the `about` value is non-null and non-empty, it retrieves article titles:
   - If `page` is supplied, it retrieves that page only.
   - If `page` is omitted, it retrieves all article pages and collects their titles.
3. **`HackerRankService`** uses Spring `RestClient` to call the upstream HackerRank JSON Mock endpoints and deserialize their responses.
4. The service returns the collected titles to the controller, which responds with HTTP 200 and the JSON array.

### Upstream API calls

The application calls these endpoints:

| Purpose | Upstream endpoint |
|---|---|
| Look up author profile | `GET https://jsonmock.hackerrank.com/api/article_users?username={author}` |
| Retrieve author articles | `GET https://jsonmock.hackerrank.com/api/articles?author={author}&page={page}` |

When no page is specified, the client starts at page 1 and continues through the `total_pages` value returned by the upstream API.

## Configuration

The upstream service settings are defined in `src/main/resources/application.yml`:

```yaml
json-mock-hacker-rank:
  baseUrl: https://jsonmock.hackerrank.com
  articleUsersUri: /api/article_users
  articlesUri: /api/articles
```

These properties are bound by `HackerRankConfig` and used to configure the `RestClient`.

## Project Structure

```text
author-history/
├── src/
│   └── main/
│       ├── java/com/jamesmain/
│       │   ├── Application.java
│       │   ├── config/
│       │   │   ├── HackerRankConfig.java
│       │   │   └── HttpClientConfig.java
│       │   ├── controller/
│       │   │   └── AuthorHistoryController.java
│       │   ├── model/dto/
│       │   │   ├── Article.java
│       │   │   ├── ArticleResponse.java
│       │   │   ├── ArticleUser.java
│       │   │   └── ArticleUserResponse.java
│       │   ├── service/
│       │   │   ├── AuthorHistoryService.java
│       │   │   └── client/
│       │   │       └── HackerRankService.java
│       │   └── resources/
│       │       └── application.yml
│       └── test/
├── pom.xml
└── README.md
```

## Build

Compile the source:

```bash
mvn clean compile
```

Package the application:

```bash
mvn clean package
```

## AI-Assisted Development

**ChatGPT (OpenAI)** was used as an AI-assisted development tool during this project. It helped support the development process by providing technical guidance, exploring implementation approaches, assisting with problem-solving, and helping refine project documentation.

ChatGPT was used as an aid to development; the project itself remains the work of its author.

## Notes

- The `author` query parameter is required by the controller.
- The optional `page` parameter is passed to the upstream articles API as supplied.
- Article titles are included in the response only when `title` or, failing that, `story_title` contains a non-empty value.
- The current service implementation only proceeds to retrieve articles when the author's `about` field is non-null and non-empty.
- Upstream HTTP errors are handled by the default error handling provided by Spring's `RestClient`; the application does not currently define a custom error response contract.
- No license is specified in the repository.
