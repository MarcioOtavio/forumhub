This is a generated minimal Spring Boot project for the "Fórum Hub" challenge.
- Run with: mvn spring-boot:run
- H2 console: http://localhost:8080/h2-console (jdbc url already configured)
- Endpoints:
  POST /auth/register  {username, password, displayName}
  POST /auth/login     {username, password} -> returns {"token":"..."}
  GET  /topicos
  GET  /topicos/{id}
  POST /topicos        (Authorization: Bearer <token>) body {title, message, courseName}
  PUT  /topicos/{id}   (only the author) same body
  DELETE /topicos/{id} (only the author)

Important: change forumhub.jwt.secret in application.properties to a long random value for production.
