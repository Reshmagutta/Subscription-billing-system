# Subscription Billing Management System

A backend subscription management system built with **Java, Spring Boot, Hibernate, and MySQL** to manage subscription creation, updates, lifecycle states, and automated expiry processing.

The application follows a layered backend architecture with RESTful APIs, validation, exception handling, database persistence, and scheduled subscription processing.

---

## Overview

The system manages the complete subscription lifecycle through a structured backend workflow.

### Key Capabilities

- Subscription creation and management
- Subscription updates
- Subscription lifecycle state management
- Automated subscription expiry processing
- RESTful API operations
- Input validation
- Exception handling
- Duplicate subscription prevention
- Scheduled background processing
- MySQL database persistence
- Hibernate-based ORM
- Layered backend architecture

---

## Technology Stack

| Category | Technologies |
|---|---|
| Language | Java |
| Backend | Spring Boot |
| ORM | Hibernate |
| Database | MySQL |
| API | RESTful APIs |
| Architecture | Layered Architecture |
| Persistence | Hibernate / MySQL |
| Validation | Backend Validation & Exception Handling |

---

## System Workflow

```text
             Client Request
                   |
                   v
            REST Controller
                   |
                   v
            Service Layer
                   |
                   v
          Validation & Business Logic
                   |
                   v
             Hibernate ORM
                   |
                   v
                MySQL


src/
├── main/
│   ├── java/
│   │   └── ...
│   │       ├── controller/
│   │       ├── service/
│   │       ├── repository/
│   │       ├── entity/
│   │       └── ...
│   │
│   └── resources/
│       └── application.properties
│
└── test/
    └── ...
