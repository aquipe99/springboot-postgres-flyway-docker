# Spring Boot Auth API 🚀

Proyecto backend desarrollado con Spring Boot que implementa un CRUD básico de usuarios con login, utilizando PostgreSQL, Flyway para migraciones, Docker para contenedorización y CI/CD con GitHub Actions y Render.

---

## 📌 Características

- CRUD básico de usuarios
- Login simple (sin seguridad avanzada aún)
- Base de datos PostgreSQL
- Migraciones con Flyway
- Contenedorización con Docker
- Despliegue en la nube (Render)
- CI/CD básico con GitHub Actions

---

## 🛠️ Tecnologías usadas

- Java 17
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Flyway
- Docker & Docker Compose
- Git & GitHub
- GitHub Actions
- Render (deploy)

---

## 📂 Estructura del proyecto
docker compose up --build


API Endpoints
Crear usuario
POST /api/usuarios
{
  "username": "test",
  "password": "1234",
  "email": "test@test.com"
}
Login
POST /api/login
{
  "username": "test",
  "password": "1234"
}
