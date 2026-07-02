# Student Management System

An interactive console-driven utility designed in Java to handle institutional student records, course track management, and mock academic grades utilizing structured MySQL database relations.

## Core Implementations
- **Full CRUD Support:** Dedicated sub-modules providing safe routines for profile Creation, Directory Reading, Parameter Updating, and Transaction Row Deletion.
- **Relational Data Mapping:** Connects foundational demographic profiles with relational subject maps utilizing targeted Primary and Foreign key configurations.
- **Strict Exception Controls:** Integrates explicit type catches to bypass incorrect input choices and ensure data continuity under edge execution states.

## Tech Stack
- **Development Language:** Java SE 
- **Database Engine:** MySQL 8.x
- **Connector Interface:** JDBC Driver (MySQL Connector/J)

## Local Project Initialization
1. Execute the structured storage initialization parameters:
   ```bash
   mysql -u root -p < schema.sql