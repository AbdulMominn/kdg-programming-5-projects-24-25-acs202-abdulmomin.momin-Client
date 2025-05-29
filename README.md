# Programming 5 - MovieInfoProject

<!-- Replace "Your Project Name" with the name of your project -->
## Project Name: MovieInfo

### Course Information
- **Course Name**: Programming 5
- **Academic Year**: 2024-2025
- **Group**: ACS202 
- **Student Name**: Abdul Momin 
- **KdG Email Address**: abdulmomin.momin@student.kdg.be 
- **Student ID**: Your Student ID <!-- Replace with your student ID -->

---

### Domain Entities

1. **Movie**: 
2. **Actor**: 
3. **Director**: 

Relationships:
- **Movie ↔ Director**: ManyToOne -> one director can have many movies, but one movie can have only one director
- **Movie ↔ Actor**: ManyToMany ->  Many movies can have many actors and many actors can have many movies

---

### Setup Instructions
#### Prerequisites
- **Java**: Version 17.0.12 
- **PostgreSQL**: Configured in Docker Compose
- **Docker & Docker Compose**: Installed on your machine
- Build the project using Gradle: **./gradlew build**
- Start the database using Docker Compose: **docker-compose up -d**

  Access the application at http://localhost:8081/login.

#### Building the Project
1. Clone the repository:
   ```bash
   https://gitlab.com/AbdulMominn/movieinfoproject.git
   or
   git@gitlab.com:AbdulMominn/movieinfoproject.git

## Week 2 - REST Endpoints and HTTP Requests

### Implemented Endpoints

<!-- List and describe your endpoints -->
- `GET /api/movie-info/{id}` – Retrieves a single Movie by ID
- `GET /api/movie-info` – Retrieves a list of all movies
- `DELETE /api/movie-info/{id}` – Deletes a specific movie by ID
- `GET /api/actors-info/search?search=c` Fetches all the actors starting from the letter c 
- `POST /api/movies-info` Adds a movie
- `GET /api/actors-info` shows all the actors
- `GET /api/actors-info/2001` shows a specific actor by ID
---

### AJAX Integration

<!-- Describe how your frontend calls the API using JavaScript -->
The following actions are triggered using the JavaScript Fetch API without refreshing the page:

- Fetching all movies and displaying them in a table.
- Add movies and displaying them in a table
- Deleting a movie when the user clicks the delete button next to a record.
- Searching/filtering movies and actors using a search bar.
- Updating Movies 

JavaScript files used:  
`/main/js/movie-delete.js`
`/main/js/movie.js`
`/main/js/movie-search.js`
`/main/js/updateMovie.js`
`/main/js/actor-search.js`

Example:
```js
async function deleteMovie(event) {

    const tableRow = event.target.closest('tr') // button > div > td > tr
    const movieId = parseInt(tableRow.id.substring(
        tableRow.id.lastIndexOf('-') + 1)) // name is saved as movie-id-{movieID}|checks the position of last hyphen then add 1 so that after hyphen all the numbers are read
    // DELETE http://localhost:8080/api/movie-info/1
    console.log('tableRow id:', tableRow.id, 'parsed movieId:', movieId);
    const response = await fetch(`/api/movies-info/${movieId}`,
        {
            method: "DELETE",
            headers: {[header]: token}
        })
    if (response.status === 204) {
        animate(
            tableRow,
            {
                opacity: 0.0,
                ease: 'linear',
                duration: 600,
                onComplete: function() {
                    tableRow.parentNode.removeChild(tableRow)
                }
            }
        )
    }
}
```
-------------------------------------------------
```
GET http://localhost:8081/api/movies-info/2004
HTTP/1.1 200 
Vary: Origin
Vary: Access-Control-Request-Method
Vary: Access-Control-Request-Headers
X-Content-Type-Options: nosniff
X-XSS-Protection: 0
Cache-Control: no-cache, no-store, max-age=0, must-revalidate
Pragma: no-cache
Expires: 0
X-Frame-Options: DENY
Content-Type: application/json
Transfer-Encoding: chunked
Date: Thu, 29 May 2025 16:36:42 GMT

{
  "movieId": 2004,
  "duration": 155,
  "budget": 1.65E8,
  "title": "Dune",
  "releaseDate": "2021-10-22",
  "genre": "HORROR",
  "director": {
    "id": 2003,
    "name": "Denis Villeneuve",
    "birthDate": "1975-06-18",
    "numberOfAwards": 6
  },
  "maintainer_id": 1
}

GET http://localhost:8081/api/movies-info/200
HTTP/1.1 404 
Vary: Origin
Vary: Access-Control-Request-Method
Vary: Access-Control-Request-Headers
X-Content-Type-Options: nosniff
X-XSS-Protection: 0
Cache-Control: no-cache, no-store, max-age=0, must-revalidate
Pragma: no-cache
Expires: 0
X-Frame-Options: DENY
Content-Length: 0
Date: Thu, 29 May 2025 16:37:41 GMT

<Response body is empty>

Response code: 404; Time: 24ms (24 ms); Content length: 0 bytes (0 B)
```
---

## Week 3 - POST and PATCH Endpoints, Validation, and MapStruct

### Implemented REST Endpoints

<!-- Update this list based on your actual endpoints -->
- `GET /api/movie-info` – Retrieve all movies
- `POST /api/movie-info` – Add a new movie
- `PATCH /api/movie-info/{id}` – Update a movie
- `DELETE /api/movie-info/{id}` – Delete a movie

All endpoints follow REST conventions with proper verbs, paths, and status codes.


### MapStruct Integration

<!-- Explain your use of MapStruct -->
- Used `MapStruct` for converting between `Actor/Movie` and `ActorDto/MovieDto`
- Mapper file location: `src/main/java/.../controllers/api/dtos/ActorInfoMapper` & `src/main/java/.../controllers/api/dtos/MovieInfoMapper`

---



## Week 4 – Spring Security & Authentication

### Seeded Users

<!-- Replace these with the actual users you've added in your seeding logic -->
The following users are seeded into the database:

| Username (Email)  | Password | Role  |
|-------------------|----------|-------|
| user@example.com  | 123      | USER  |
| user2@example.com | 123      | USER  |
| user3@example.com | 123      | USER  |
| admin@admin.com   | 123      | ADMIN |


> These are dummy passwords. Passwords are securely hashed in the database using BCrypt.

---

### Authentication & Authorization

#### ✅ Custom Login
- A custom login form is available at:

  [Login Page](http://localhost:8081/login)

  [Signup Page](http://localhost:8081/signup)
#### ✅ Public Page (Accessible Without Login)
- Example:  
  [ShowMovies](http://localhost:8081/movies) 

  [ShowActors](http://localhost:8081/actors)

   These pages is accessible to all users, even when not logged in.

#### ✅ Protected Page (Requires Login)
- Example:  
  [MoviesDetails Page](http://localhost:8081/SearchMovie)

  [ActorDetails Page](http://localhost:8081/SearchActor)

  [Add Movies Page](http://localhost:8081/movie/new)

  [Add Actors Page](http://localhost:8081/actor/new)

  Only authenticated users can access these pages.


### Implementation Details

- **User Entity**: `User.java`  
  Persisted to the database with fields like email, password, roles, etc.

- **Password Hashing**:  
  Passwords are stored using **BCrypt** via Spring Security.

- **CSRF Protection**:  
  Temporarily disabled for development and ease of testing AJAX requests.
  Enabled for production now.

- **Security Configuration File**:  
  `SecurityConfig.java` – defines login paths, access rules, and security filters.

---
### UI Behavior (Dynamic Content)

- If logged in:
    - The user can see their email on every page
    - Extra book details or admin-only actions are visible

- If not logged in:
    - Certain fields/actions are hidden (e.g., price, delete button)
    - Attempts to visit protected pages redirect to the login page

> Note: UI visibility changes (like navbar links) are not counted as core security; actual server-side checks are implemented.

---

### Notes

- The REST API remains fully functional and accessible based on roles (e.g., POST/DELETE require authentication).
- AJAX calls respect the logged-in user's context — for example, unauthenticated users cannot delete books via JavaScript.

---

## Week 5 – Complex Authorization with Roles & Ownership


### Roles & Permissions Overview

<!-- Update these permissions based on your logic -->
| Action                | Guest | USER       | ADMIN       |
|-----------------------|-------|------------|-------------|
| View public pages     | ✅     | ✅          | ✅          |
| Register / Login      | ✅     | ✅          | ✅          |
| Create new movie      | ❌     | ✅ (owner)  | ✅          |
| Edit own movie        | ❌     | ✅          | ✅          |
| Edit others’ movies   | ❌     | ❌          | ✅          |
| Delete own movies     | ❌     | ✅          | ✅          |
| Delete others’ movies | ❌     | ❌          | ✅          |
 search movies      | ✅     | ✅          | ✅          |

---

### Restricted Content for Unauthenticated Users


- The **Movie and Actor** page displays basic movies titles for anonymous users, but detailed info (e.g., director info, budget updates) is only shown to logged-in users.
- Link to the restricted page:  
  [Details with ID 2000](http://localhost:8081/movieDetails/2000)

---

### Ownership Logic & Authorization Example

- Authenticated users (Maintainers) see **edit/delete** buttons for **their own movies**.
- Admin users see these buttons for **all movies**.
- Anonymous users see **no modification options** and cannot trigger API endpoints.

Example page where this logic is visible:  
[Movies Management Page](http://localhost:8081/movies)

---

### CSRF Protection

- **CSRF protection is enabled** across all forms and endpoints.
- AJAX requests use a CSRF token provided by Spring via a meta tag:
```html
<meta name="_csrf" content="${_csrf.token}">
<meta name="_csrf_header" content="${_csrf.headerName}">
```
---

## Week 6 – Testing, Spring Profiles & Seeding Strategies

---

### Spring Profiles

<!-- Replace with your actual profile names -->
We have implemented the following Spring profiles:

- **`application.properties`**: used during regular development with seeded sample data
- **`application-test.properties`**: used during automated test execution to avoid interference with prod data

Configuration files:
- `application.properties`
- `application-test.properties`

The test profile disables application-level seeding and points to another db for clean, isolated test runs.

---

### Running Tests from the Command Line

```bash
# Run tests using Maven
./mvnw test -Dspring.profiles.active=test

# Or if you're using Gradle
./gradlew test -Dspring.profiles.active=test

```
---

## Week 8 – Presentation Layer Integration Tests & Authorization Testing

---

### Updated Command-Line Test Execution

To run **all tests**, including REST API, MVC, and role-based tests, using the correct Spring profile:

```bash
# Gradle (recommended)
./gradlew test -Dspring.profiles.active=test

# Maven (if applicable)
./mvnw test -Dspring.profiles.active=test
```

- [MovieInfoControllerTest.java](src/test/java/be/kdg/programming5/movieinfoproject/controllers/api/MovieInfoControllerTest.java) API & Roles
- [MovieServiceTest.java](src/test/java/be/kdg/programming5/movieinfoproject/services/MovieServiceTest.java)
- [ActorControllerTest.java](src/test/java/be/kdg/programming5/movieinfoproject/controllers/mvc/ActorControllerTest.java) MVC

---

## Week 10 – Unit Testing with Mocking & Continuous Integration

---

### ✅ Test Execution – Updated Instructions

Run all tests with a single command:

```bash
# Gradle (preferred)
./gradlew test -Dspring.profiles.active=test

# Maven (if used)
./mvnw test -Dspring.profiles.active=test
```

[MovieInfoControllerUnitTest.java](src/test/java/be/kdg/programming5/movieinfoproject/controllers/api/MovieInfoControllerUnitTest.java)
[MovieServiceUnitTest.java](src/test/java/be/kdg/programming5/movieinfoproject/services/MovieServiceUnitTest.java)

✅ GitLab CI Test Report
https://gitlab.com/AbdulMominn/movieinfoproject/-/pipelines/1843020547

---

## Week 11 – Separate Client Project 

---

### ✅ Project Setup (Client)

- **Project Type**: Standalone client-side project
- **Tools & Tech Used**:
  - `npm`
  - `webpack`
  - `ESLint`
  - `dprint`
  - `Sass` (SCSS)
  - `Bootstrap` (customized)
  - `JavaScript (no frameworks)`

> ⚠️ Note: This client project is separate from your Spring Boot backend.

---

### ✅ SCSS Features Used

- ✅ Nesting
- ✅ Variables (e.g., `$primary-color`)

---

### ✅ Bootstrap Customization

- Bootstrap was installed using npm and loaded in `style.scss`.
- Customized theme colors using SCSS overrides (e.g., `$primary`, `$secondary`).

---

### ✅ Scripts & Commands
📦 Install Dependencies
```bash
npm init //generates package.json
npm install
or 
npm i
```
🚀 Execute Script
```bash
npm run build
```
🧹 Format & Lint
```bash

npm install -D dprint
npx dprint init

npm init @eslint/config@latest
```
🔧 Build for Production
```bash

npm run build
```
## File Structure
```
├───main
│   ├───java
│   │   └───be
│   │       └───kdg
│   │           └───programming5
│   │               └───movieinfoproject
│   │                   ├───controllers
│   │                   │   ├───api
│   │                   │   │   └───dtos
│   │                   │   ├───converter
│   │                   │   └───mvc
│   │                   │       └───viewmodel
│   │                   ├───domain
│   │                   ├───repositories
│   │                   ├───security
│   │                   └───services
│   ├───js
│   │   └───util
│   ├───resources
│   │   ├───sql
│   │   ├───static
│   │   │   ├───css
│   │   │   ├───images
│   │   │   └───js
│   │   └───templates
│   │       └───fragments
│   └───scss
└───test
├───java
│   └───be
│       └───kdg
│           └───programming5
│               └───movieinfoproject
│                   ├───controllers
│                   │   ├───api
│                   │   └───mvc
│                   ├───repositories
│                   └───services
└───resources
```

# 📦 Programming 5 – Week 12 (Embedded Frontend Setup)

## 📁 Project Setup

This is an **embedded frontend** project using **npm** and **webpack**. The frontend is part of the Spring Boot backend repository and located under the `/frontend` folder.

All JavaScript code follows **ES modules** structure, and styling is written in **SCSS** with customized **Bootstrap**.

---

## 🚀 Build Instructions
```bash
npm run build
```

### 📦 Install dependencies
```bash
cd frontend
npm install
```

## 🎨 SCSS Features
SCSS is used throughout the project. Features implemented:

**Nesting**: Used for header and nav styling

**Variables**: Defined in _variables.scss

Files:
- [/src/main/scss/style.scss]()
- [/src/main/scss/_variables.scss]()

### 🎈 Bootstrap Icon
Icon Added: bi bi-trash3-fill
Icon Added: bi bi-info-square-fill
Icon Added: bi bi-search

Location: Search button in find movies, inside table

URL: http://localhost:8081/movies

Source File: [ShowMovies.html](src/main/resources/templates/ShowMovies.html)

### ✅ Client-Side Validation
Library: joi

Validated Form:Movie addition form

Validation Rules:
```js
duration: Joi.number()
.integer()
.min(5)
.max(1000)
.required()
.messages({
'number.base': 'Duration must be a number',
'number.min': 'Duration should be more than 5',
'number.max': 'Duration should not exceed 500 minutes',
'any.required': 'Duration is required'
})
```
URL: http://localhost:8081/movie/new

Source File: [movie.js](src/main/js/movie.js)

### 🧩 JavaScript Dependencies Added
1. **Joi**

Purpose: Form validation

Source: [movie.js](src/main/js/movie.js)

**Action**: Try submitting form with invalid data; error messages appear

2. **animatejs**

Purpose: animations 

Source: [movie-delete.js](src/main/js/movie-delete.js)

Action: Used to give more style to delete/add something fade in and out 


<h1 style="color: #297c21;">COMPLETED</h1>