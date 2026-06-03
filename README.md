# Web Connected to Backend - Game & News Portal

This repository contains a full-stack web application developed with **Spring Boot**. The project manages a dynamic portal featuring **User accounts**, a **Game database**, and a **News system**, all connected through a central **REST API** and a persistent **Database**.

Developed in collaboration with **[JFuB](https://github.com/JorgeFuentesBarrio)** and **[PabloGDL](https://github.com/PabloGDL)**.

## 🚀 Project Overview

The application is structured into three core modules (Repositories) that interact with the backend:
* **User Management:** Handling registration, authentication, and user profiles.
* **Game Repository:** A database-driven catalog of games with detailed metadata.
* **News Feed:** A system for creating (for admins), storing, and displaying news.

## 🛠 Tech Stack

* **Backend:** Spring Boot (Java)
* **API:** RESTful Web Services
* **Database:** SQL-based persistence (managed via Spring Data JPA)
* **Frontend:** Web-connected interface (HTML/CSS/JS)

## ⚙️ How to Run

To run this project, follow these steps:

1. **Locate the Main Class:**
   Navigate to the following path in the project structure:
   `practica_aplicacion/src/main/java/PracticaAplicacion.java`

2. **Run the Application:**
   Right-click `PracticaAplicacion.java` and select **Run** (ensure it runs as a **Spring Boot** application).

3. **Access the Web Interface:**
   Once the server has started, open your web browser and go to:
   [https://localhost:8080](https://localhost:8080)

> **Note:** Since the project uses an HTTPS local connection, your browser may show a "Your connection is not private" warning. Click on **Advanced** and then **Proceed to localhost (unsafe)** to enter the site.
