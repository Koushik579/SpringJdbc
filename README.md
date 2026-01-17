🌱 Spring JDBC Console Application

This project is a console-based Java application demonstrating the use of Spring JDBC (JdbcTemplate) for interacting with a relational database.
It focuses on clean separation of concerns using Spring configuration, RowMapper, and domain beans.
🚧 Project Status

Completed – Core JDBC functionality implemented

This project is meant for learning and practice of Spring JDBC concepts.
🎯 Purpose of the Project

    Understand Spring JDBC architecture

    Learn how to use JdbcTemplate

    Practice RowMapper implementation

    Avoid boilerplate JDBC code

    Apply basic Spring configuration using Java config

🛠 Tech Stack
Backend

    Java

    Spring Framework (Spring JDBC)

    JdbcTemplate

Build Tool

    Maven

Database

    Any relational DB (MySQL / PostgreSQL supported with config change)

📁 Project Structure

SpringJdbc/
├─ pom.xml
├─ src/
│  ├─ main/
│  │  └─ java/
│  │     └─ com/koushik/
│  │        ├─ beans/
│  │        │  └─ Customers.java
│  │        ├─ mapper/
│  │        │  └─ CustomerMaper.java
│  │        ├─ resources/
│  │        │  └─ SpringConfig.java
│  │        └─ SpringJdbc/
│  │           └─ App.java   <-- Main class
│  └─ test/
│     └─ java/
│        └─ AppTest.java
└─ target/

▶️ How the Application Works

    App.java contains the main method

    SpringConfig.java configures:

        DataSource

        JdbcTemplate

    Customers.java is the model/bean class

    CustomerMaper.java maps database rows to Customers objects

    All database operations are executed using JdbcTemplate

🚀 How to Run the Project
Prerequisites

    Java JDK 8+

    Maven

    A running database (MySQL / PostgreSQL)

    Proper JDBC driver dependency in pom.xml

Steps

    Clone the repository

    Open the project in IDE (IntelliJ / Eclipse / NetBeans)

    Update database credentials in SpringConfig.java

    Ensure database server is running

    Run the main class:

com.koushik.SpringJdbc.App

🧠 Key Concepts Practiced

    Spring Java-based configuration

    JdbcTemplate CRUD operations

    RowMapper usage

    Dependency Injection

    Clean JDBC abstraction

    Console-based Spring application setup

🔮 Possible Enhancements

    Add full CRUD operations

    Introduce DAO layer

    Add exception handling

    Externalize DB config using application.properties

    Add logging

    Add unit tests for DAO methods

👤 Author

Koushik Karmakar
Learning Java Backend Development, Spring Framework & Database Technologies
📌 Notes

This project is created purely for learning Spring JDBC and understanding how JdbcTemplate simplifies database interaction interaction compared to plain JDBC. 
