# Chinese Learning App

<p align="center">
  <img src="https://img.shields.io/badge/Java-17-orange" alt="Java 17" />
  <img src="https://img.shields.io/badge/Spring%20Boot-4.x-brightgreen" alt="Spring Boot 4" />
  <img src="https://img.shields.io/badge/Status-Active-blue" alt="Active" />
</p>

A practical Chinese vocabulary learning app built with Spring Boot, designed to help users learn, collect, and review Chinese words in a fast and intuitive way.

## Why this app

This project focuses on real-world learning instead of static word lists. It helps users:

- add Chinese words quickly
- keep vocabulary organized
- auto-fill pinyin and English definitions
- reduce repeated manual input
- practice with a clean learning workflow

## Key features

- User signup and login
- Word creation, update, and deletion
- Vocabulary list management
- Dictionary-based auto-complete for Chinese / pinyin / English
- Practice and review pages
- Realistic themed vocabulary sets (daily life, travel, study, work, tech, etc.)
- Spring Boot backend with a simple frontend experience

## Highlights

- Smart auto-fill: enter any one field and complete the rest
- Safe data handling: never overwrite existing user input
- Practical vocabulary: built for everyday situations and real learning use
- Extensible design: vocabulary grows through text files and curated theme batches
- Clean app flow: simple, focused, and learner-friendly

## Demo workflow

Users can:

1. open the app and sign up or log in
2. add a word in Chinese
3. enter just one field, such as Chinese, pinyin, or English
4. let the app auto-fill the remaining fields
5. review the word list and continue practicing

## Tech stack

- Java 17
- Spring Boot 4
- Spring MVC
- Spring Data JPA
- Spring Security
- H2 database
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

### Run the app

```bash
./mvnw spring-boot:run
```

Then open:

```text
http://localhost:8080
```

## Feature summary

- Smart dictionary auto-fill from any one field
- Safe user-first behavior that never overwrites typed values
- Practical themed vocabulary for real-life learning
- Clean CRUD flow for word management
- A simple learner-focused workflow for daily study

## Main endpoints

### Auth

- `POST /api/users/signup`
- `POST /api/users/login`

### Words

- `POST /api/words/add`
- `GET /api/words/all`
- `GET /api/words/count`
- `PUT /api/words/{id}`
- `DELETE /api/words/{id}`

### Dictionary auto-fill

- `POST /api/dictionary/auto-fill`

Example payload:

```json
{
  "hanzi": "学校",
  "pinyin": "",
  "english": ""
}
```

## Dictionary behavior

The app supports auto-fill from any non-empty field and never overwrites existing values. This means users can type a single piece of information and let the system fill the missing pieces safely.

## Notes

- The project keeps vocabulary in text files for easy expansion.
- The dictionary is designed to grow with practical themes such as daily life, work, study, travel, and technology.
- This is a feature-focused learning app and is suitable as a foundation for a larger Chinese study platform.

## Preview

The app is designed to feel lightweight and focused on learning flow:

- add words without repeated typing
- auto-fill missing data from a dictionary
- review and practice from a simple interface
- expand vocabulary by theme over time

## License

This project currently does not declare a formal license file. Please check the repository policy before reuse or distribution.
