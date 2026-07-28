# 🏅 Olympic Management System

## 📌 Description

Olympic Management System est une application développée avec Spring Boot permettant la gestion complète des Jeux Olympiques.

Le projet expose :

- une API REST documentée avec Swagger ;
- des Web Services SOAP ;
- une base de données MySQL.

---

## 🚀 Technologies

- Java 21
- Spring Boot
- Spring Data JPA
- Spring Web
- Spring Web Services (SOAP)
- MySQL
- Maven
- Swagger / OpenAPI
- Git & GitHub

---

## 📂 Architecture

```
Controller
Service
Repository
Entity
DTO
Mapper
SOAP Endpoint
```

---

## ✅ Fonctionnalités

- Gestion des pays
- Gestion des disciplines
- Gestion des athlètes
- Gestion des épreuves
- Gestion des résultats
- Attribution automatique des médailles
- Tableau des médailles
- Classement des pays
- Dashboard
- API REST
- Web Services SOAP

---

# 📸 Captures d'écran

## Swagger

![Swagger](Capture/swagger.png)

---

## SOAP

![SOAP](Capture/soap.png)

---

## Dashboard

![Dashboard](Capture/dashboard.png)

---

## Tableau des Schema

![Schema](Capture/schema.png)

---

## Collection Postman

![Postman](Capture/postman.png)


## 📖 Documentation REST

Swagger :

http://localhost:8086/swagger-ui/index.html

---

## 🌐 SOAP

WSDL :

http://localhost:8086/ws/olympic.wsdl

Services disponibles :

- getCountries
- getAthletes
- getResults
- getMedalTable

---


## 🛠 Installation

```bash
git clone https://github.com/fatymalo/olympic-management-system.git
```

Configurer MySQL dans :

```
application.properties
```

Puis lancer :

```bash
mvn spring-boot:run
```

---

## 👨‍💻 Auteur

Fatymalo