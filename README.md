# 🌿 FreshTrack – Smart Food Expiry Alert & Food Waste Reducer

**A Java-based web application developed as a VTU 3rd Semester CSE Micro Project (2025 Scheme).**

## 📌 About the Project

FreshTrack is a food management system designed to help users keep track of food items and their expiry dates. It helps reduce food wastage by displaying expiry alerts and organizing food inventory in one place.

The application provides a simple and user-friendly interface where users can add food items, monitor their expiry status, and remove items from their inventory.

## ✨ Features

- Add food items with quantity and expiry date.
- View all stored food items.
- Identify expired food products.
- Get alerts for items expiring soon.
- View fresh, expiring and expired food categories.
- Delete food items from the inventory.
- Search and manage food records.
- Responsive and visually appealing cottagecore-inspired interface.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Backend programming |
| Spring Boot | Application framework |
| MySQL | Database |
| Spring Data JPA | Database operations |
| HTML | Web page structure |
| CSS | Styling and design |
| JavaScript | Frontend functionality |
| Maven | Project management |

## ⚙️ Application Requirements

- Java JDK
- MySQL Server
- MySQL Workbench
- Visual Studio Code or another Java IDE
- Git

## 🚀 How to Run the Project

### 1. Clone the repository

```bash
git clone https://github.com/alfiyafatima147-lang/fresh-track-project.git
```

### 2. Open the project folder

```bash
cd fresh-track-project
```

### 3. Create the MySQL database

Open MySQL Workbench and execute:

```sql
CREATE DATABASE freshtrack;
```

### 4. Configure database credentials

Open:

`src/main/resources/application.properties`

Set your database username and password using environment variables:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/freshtrack
spring.datasource.username=root
spring.datasource.password=${DB_PASSWORD}
```

Set the `DB_PASSWORD` environment variable to your own MySQL password before running the application.

### 5. Run the Spring Boot application

On Windows PowerShell:

```powershell
$env:DB_PASSWORD="YOUR_MYSQL_PASSWORD"
.\mvnw.cmd spring-boot:run
```

### 6. Open the website

Visit:

http://localhost:8080

## 📷 Screenshots

Screenshots of the FreshTrack application will be added here.

## 🎯 Project Objective

The main objective of FreshTrack is to encourage better food management habits and minimize unnecessary food wastage by helping users monitor expiry dates efficiently.

## 👩‍💻 Developed By

**Alfiya Fatima**  
**Aisha Fazal Matin**

B.Tech – Computer Science and Engineering  
VTU – 3rd Semester  
2025 Scheme

## 📄 Academic Project

This project is developed for academic purposes as part of the Java Micro Project for the third semester of Computer Science and Engineering.

---

**FreshTrack – Track Freshness. Reduce Waste. 🌿**
