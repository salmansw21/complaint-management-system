READ ME FIRST
==============

Project: Complaint Management System

This project has been built using:
- Java (Spring Boot)
- Hibernate / JPA
- Thymeleaf
- HTML, CSS, Bootstrap

Database:
- You need to install MySQL.
- Create a database with the name: cms_db
- (Optional) You can configure another database (e.g., MongoDB) in application.properties if preferred.

Running the Project:
- This project was developed in Eclipse IDE, but you can use any IDE of your choice (IntelliJ, VS Code, etc.).
- Open the main class: ComplaintManagementApplication.java
- Right-click → Run As → Java Application
- By default, the application runs on port 8080.

Accessing the Application:
- Open your browser and go to: http://localhost:8080/auth/login
- You will land on the Login Page.
- New users can click "Create New Account" to register themselves.
- There is also an SQL file provided with initial admin values. 
  → To load this, open application.properties and uncomment the relevant lines so the SQL script runs once.
  → After running it the first time, comment them back to avoid issues on restart.

Notes:
- This application is still under development, so more features are expected in future versions.
- Screenshots are attached in the repository for reference.

Enjoy using the Complaint Management System! developed by Salman Khan
