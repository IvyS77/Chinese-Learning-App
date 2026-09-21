# Chinese Learning App

A practical Chinese vocabulary learning application built with Spring Boot. It helps learners manage Chinese words, review vocabulary, and fill in missing information such as pinyin and English definitions with minimal manual effort.

## Overview

Chinese Learning App is a lightweight learning platform focused on real-world Chinese vocabulary acquisition. The app is designed to help users build a personal vocabulary bank efficiently while reducing repetitive manual input.

Instead of requiring users to type every field manually, the app supports auto-fill from any one of the following inputs:

- Chinese characters
- Pinyin
- English definition

This makes the learning workflow faster, smoother, and much more practical for everyday use.

## Why this project exists

Many Chinese learning apps focus only on simple word lists or difficult dictionary lookups. This project aims to solve a more common problem:

- users want to add words quickly
- they want fewer repeated steps
- they want dictionary support that respects what they already typed
- they want practical words from real-life contexts

## Core features

### 1. User authentication

- sign up
- log in
- password hashing with BCrypt
- protected API and page access

### 2. Vocabulary management

- add new words
- view all saved words
- update entries
- delete entries
- view word details

### 3. Auto-complete dictionary flow

The app can auto-fill the remaining fields when a user enters any one of the values below:

- Chinese word
- pinyin
- English meaning

It also avoids overwriting existing data, which means the user always keeps priority over the system.

### 4. Practice and review

The project includes pages and routes for learning and reviewing vocabulary so the app is not just a storage system but also a practice tool.

### 5. Real-world vocabulary sets

The dictionary is built with practical themes such as:

- daily life
- travel
- study
- work and business
- technology and modern life
- city and transportation

## Tech stack

- Java 17
- Spring Boot 4
- Spring MVC
- Spring Data JPA
- Spring Security
- H2 Database
- MySQL support
- Maven
- HTML / CSS / JavaScript

## Project structure

```text
src/
├── main/
│   ├── java/
│   │   └── com/chineselearningapp/
│   │       ├── config/
│   │       ├── controller/
│   │       ├── dto/
│   │       ├── entity/
│   │       ├── exception/
│   │       ├── repository/
│   │       └── service/
│   └── resources/
│       ├── static/
│       ├── application.properties
│       ├── chinese_vocab.txt
│       └── hanzi_pinyin.txt
└── test/
    └── java/
```

## Quick start

### Prerequisites

- JDK 17+
- Maven

### Run the application

```bash
./mvnw spring-boot:run
```

Open the app in a browser:

```text
http://localhost:8080
```

## API overview

### Authentication

- `POST /api/users/signup`
- `POST /api/users/login`

### Word management

- `POST /api/words/add`
- `GET /api/words/all`
- `GET /api/words/count`
- `PUT /api/words/{id}`
- `DELETE /api/words/{id}`

### Dictionary lookup and auto-fill

- `POST /api/dictionary/auto-fill`

Example request:

```json
{
  "hanzi": "学校",
  "pinyin": "",
  "english": ""
}
```

Example response:

```json
{
  "success": true,
  "data": {
    "hanzi": "学校",
    "pinyin": "xué xiào",
    "english": "school"
  },
  "message": "Found in vocabulary dictionary"
}
```

## Design goals

This project emphasizes several principles:

- reduce repetitive manual input
- speed up vocabulary learning
- avoid overwriting user-entered values
- support practical, high-frequency vocabulary
- provide a solid foundation for future learning features

## Notes

- Vocabulary content is stored in plain text files for easy maintenance and expansion.
- The dictionary can grow continuously with new thematic content.
- The app is well suited as a learning-focused foundation for a larger Chinese study platform.

## License

This project does not currently include a formal license file. Please review your repository policy before reusing or distributing the project.
