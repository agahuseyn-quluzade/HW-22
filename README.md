# ABBTech Market Place Service

Spring Boot based market place service for working with brands, categories and items.

## Tech Stack

- Java 21
- Spring Boot 3.4.3
- Spring Data JPA / JDBC
- PostgreSQL
- Gradle
- Lombok

## Run Locally

```bash
./gradlew bootRun
```

On Windows:

```bash
gradlew.bat bootRun
```

## Tests

```bash
./gradlew test
```

On Windows:

```bash
gradlew.bat test
```

## Lombok Usage

Lombok dependency is configured in [build.gradle](build.gradle):

```gradle
implementation("org.projectlombok:lombok:1.18.44")
annotationProcessor 'org.projectlombok:lombok:1.18.44'
```

The files below are the parts of the project where Lombok is used.

| Layer | File | Lombok annotations | Purpose |
| --- | --- | --- | --- |
| Request DTO | [RequestBrandDto](src/main/java/com/abbtech/dto/request/RequestBrandDto.java) | `@Data`, `@Builder`, `@AllArgsConstructor` | Generates accessors, builder and all-args constructor for brand request data. |
| Request DTO | [RequestBrandItemDto](src/main/java/com/abbtech/dto/request/RequestBrandItemDto.java) | `@Data`, `@Builder`, `@AllArgsConstructor` | Generates boilerplate for brand-with-items request data. |
| Request DTO | [RequestCategoryDto](src/main/java/com/abbtech/dto/request/RequestCategoryDto.java) | `@Data`, `@Builder`, `@AllArgsConstructor` | Generates boilerplate for category request data. |
| Request DTO | [RequestItemDto](src/main/java/com/abbtech/dto/request/RequestItemDto.java) | `@Data`, `@Builder`, `@AllArgsConstructor` | Generates boilerplate for item request data. |
| Response DTO | [ResponseBrandDto](src/main/java/com/abbtech/dto/response/ResponseBrandDto.java) | `@Data`, `@Builder`, `@AllArgsConstructor` | Generates accessors, builder and all-args constructor for brand responses. |
| Response DTO | [ResponseCategoryDto](src/main/java/com/abbtech/dto/response/ResponseCategoryDto.java) | `@Data`, `@Builder`, `@AllArgsConstructor` | Generates boilerplate for category responses. |
| Response DTO | [ResponseItemDto](src/main/java/com/abbtech/dto/response/ResponseItemDto.java) | `@Data`, `@Builder`, `@AllArgsConstructor` | Generates boilerplate for item responses. |
| Entity | [Brand](src/main/java/com/abbtech/model/Brand.java) | `@Data`, `@NoArgsConstructor` | Generates getters, setters and no-args constructor required by JPA. |
| Entity | [Category](src/main/java/com/abbtech/model/Category.java) | `@Data`, `@NoArgsConstructor` | Generates getters, setters and no-args constructor required by JPA. |
| Entity | [Item](src/main/java/com/abbtech/model/Item.java) | `@Data`, `@NoArgsConstructor` | Generates getters, setters and no-args constructor required by JPA. |
| Service | [BrandServiceImpl](src/main/java/com/abbtech/service/impl/BrandServiceImpl.java) | `@RequiredArgsConstructor` | Generates constructor injection for final repository fields. |
| Service | [CategoryServiceImpl](src/main/java/com/abbtech/service/impl/CategoryServiceImpl.java) | `@RequiredArgsConstructor` | Generates constructor injection for final repository fields. |
| Service | [ItemServiceImpl](src/main/java/com/abbtech/service/impl/ItemServiceImpl.java) | `@RequiredArgsConstructor` | Generates constructor injection for final repository fields. |

## Project Structure

```text
src/main/java/com/abbtech
├── controller
├── dto
│   ├── request
│   └── response
├── exception
├── exception2
├── model
├── repository
└── service
```
