# My IMDB App - Spring Boot
### Made by: Student
### Subject: Web Development Assignment

---

## How to Run

1. Make sure Java 17 is installed
2. Open terminal in project folder
3. Run this command:
```
./mvnw spring-boot:run
```
(on windows use `mvnw.cmd spring-boot:run`)

4. App starts at: **http://localhost:8080**

---

## H2 Database Console
You can see all data at: http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:mem:imdbdb`
- Username: `sa`
- Password: (leave empty)

---

## API Endpoints - Use Postman to test these

---

### MOVIES

#### 1. Add a Movie
- **Method:** POST
- **URL:** `http://localhost:8080/api/movies`
- **Body (raw JSON):**
```json
{
    "title": "Inception",
    "genre": "Sci-Fi",
    "releaseYear": 2010,
    "description": "A thief who steals corporate secrets through dream-sharing technology"
}
```

---

#### 2. Get All Movies
- **Method:** GET
- **URL:** `http://localhost:8080/api/movies`

---

#### 3. Get Movie by ID
- **Method:** GET
- **URL:** `http://localhost:8080/api/movies/1`

---

#### 4. Get Movies by Genre
- **Method:** GET
- **URL:** `http://localhost:8080/api/movies/genre/Action`

(replace Action with any genre like Comedy, Horror, Drama etc)

---

#### 5. Search Movie by Title
- **Method:** GET
- **URL:** `http://localhost:8080/api/movies/search?title=incep`

---

#### 6. Update Movie
- **Method:** PUT
- **URL:** `http://localhost:8080/api/movies/1`
- **Body (raw JSON):**
```json
{
    "title": "Inception Updated",
    "genre": "Thriller",
    "releaseYear": 2010,
    "description": "Updated description here"
}
```

---

#### 7. Delete Movie
- **Method:** DELETE
- **URL:** `http://localhost:8080/api/movies/1`

---

### RATINGS

#### 8. Rate a Movie (1 to 10)
- **Method:** POST
- **URL:** `http://localhost:8080/api/movies/1/rate`
- **Body (raw JSON):**
```json
{
    "rating": 8.5
}
```

Rate the same movie multiple times with different values to see average update!

---

### CAST

#### 9. Add Cast Member to Movie
- **Method:** POST
- **URL:** `http://localhost:8080/api/movies/1/cast`
- **Body (raw JSON):**
```json
{
    "name": "Leonardo DiCaprio",
    "role": "Actor",
    "character": "Dom Cobb"
}
```

For director just leave character empty:
```json
{
    "name": "Christopher Nolan",
    "role": "Director",
    "character": ""
}
```

---

#### 10. Get Cast of a Movie
- **Method:** GET
- **URL:** `http://localhost:8080/api/movies/1/cast`

---

#### 11. Delete Cast Member
- **Method:** DELETE
- **URL:** `http://localhost:8080/api/cast/1`

---

## Sample Data to Test With

First add these movies then add cast and rate them:

**Movie 1:**
```json
{ "title": "The Dark Knight", "genre": "Action", "releaseYear": 2008, "description": "Batman faces the Joker" }
```

**Movie 2:**
```json
{ "title": "Titanic", "genre": "Romance", "releaseYear": 1997, "description": "Ship sinks, love story" }
```

**Movie 3:**
```json
{ "title": "Avengers Endgame", "genre": "Action", "releaseYear": 2019, "description": "Avengers vs Thanos final fight" }
```

---

## NOTE
- Data is saved in memory so it will reset when you restart the app
- Rating is average of all ratings given (like real IMDB)
- Rating must be between 1 and 10
