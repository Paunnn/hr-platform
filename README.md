# HR Platform

A simple REST API for managing job candidates and their skills, built with Spring Boot and React. Other than that implemented JUnit tests that confirm this working.

## How to run

**Backend:**
```
mvn spring-boot:run
mvn test (for tests)
```

**Frontend:**
```
cd frontend
npm install
npm run dev
```

Swagger UI: `http://localhost:8080/swagger-ui.html`

Frontend: `http://localhost:5173`

## Database setup

Create a PostgreSQL database named hr_platform and update the credentials in application.properties.

## Most challenging part

The most interesting part for me was working with the relationship between candidates and skills.

At first, I tried to store skills as a list inside the candidate. But that didn’t work well, because the same skill (like "Java programming") would be repeated for every candidate.

So I changed it to a many to many relationship using a join table (candidate_skill). This way, each skill exists only once in the database and can be linked to multiple candidates.

I also had an issue when removing skills from a candidate. It didn’t work correctly at first. The problem was that I didn’t implement equals and hashCode in the Skill class. Since I’m using a Set, Java needs these methods to know if two objects are the same.

I used PostgreSQL because I've worked with it before in university projects so I didn't have to spend time setting it up. Rest of the task was straightforward since I already had experience with Spring Boot and React.
