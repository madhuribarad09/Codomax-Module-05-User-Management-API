# User Management REST API
## Codomax Module 05 – Java Web & REST API Development

A beginner-friendly Spring Boot REST API demonstrating MVC layers, CRUD operations,
JPA/Hibernate, MySQL, validation, and centralized exception handling.

## Requirements
- JDK 17
- Eclipse IDE with Spring Tools (or another Maven-capable IDE)
- MySQL Server
- Postman

## Setup
1. Extract the ZIP file.
2. In Eclipse, choose **File → Import → Maven → Existing Maven Projects**.
3. Select the extracted `UserManagementAPI` folder and finish the import.
4. In MySQL, create the database:

   ```sql
   CREATE DATABASE codomax_user_db;
   ```

5. Open `src/main/resources/application.properties`.
6. Replace `YOUR_MYSQL_PASSWORD` with your local MySQL password.
7. Wait for Maven dependencies to download.
8. Run `UserManagementApplication.java` as **Java Application** or **Spring Boot App**.

The API runs at `http://localhost:8080`.

## API endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/users` | Create a user |
| GET | `/api/users` | Get all users |
| GET | `/api/users/{id}` | Get one user |
| PUT | `/api/users/{id}` | Update a user |
| DELETE | `/api/users/{id}` | Delete a user |

## Example JSON body
Use this body for POST and PUT requests in Postman:

```json
{
  "name": "Aarav Sharma",
  "email": "aarav@example.com",
  "department": "IT"
}
```

## Postman testing
Set the request URL to `http://localhost:8080/api/users` and select the HTTP method.
For POST and PUT, choose **Body → raw → JSON** and paste the example JSON.

Suggested test order:
1. POST `/api/users` – create a user.
2. GET `/api/users` – view all users.
3. GET `/api/users/1` – view one user (use the ID returned by POST).
4. PUT `/api/users/1` – update that user.
5. DELETE `/api/users/1` – delete that user.
6. GET `/api/users/1` – confirm the not-found response.

## Important
- Do not upload your real database password to GitHub.
- This is a learning project. Review and understand each class before submitting it.
- The project has been prepared as source code; it has not been run against your local MySQL setup.
