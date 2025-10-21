# REST API Testing with RestAssured

This project demonstrates API testing using RestAssured and TestNG for CRUD operations on Swagger's Petstore User API.

## 🔧 Technologies
- Java 11
- Maven
- RestAssured
- TestNG
- Swagger Petstore API

## 🚀 How to Run
1. Clone the repository
2. Run `mvn test`

## 📦 Endpoints Used
- POST /user
- GET /user/{username}
- PUT /user/{username}
- DELETE /user/{username}

## 📁 Folder Structure
- `base/` – Base class with URI setup
- `tests/` – Test classes for user endpoints
- `utils/` – POJO class for user payload

## ✅ Test Cases
- Create User
- Read User
- Update User
- Delete User
