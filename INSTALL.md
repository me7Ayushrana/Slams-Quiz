# Tooling & Installation Guide

## 1. JDK 17+ Installation
- **Download**: [Oracle JDK 17](https://www.oracle.com/java/technologies/downloads/#java17) or [OpenJDK](https://adoptium.net/).
- **Environment Variables**:
  - `JAVA_HOME`: Path to your JDK installation.
  - `Path`: Add `%JAVA_HOME%\bin` (Windows) or update shell profile (Mac/Linux).

## 2. IntelliJ IDEA
- **Download**: [IntelliJ IDEA](https://www.jetbrains.com/idea/download/).
- Community Edition is sufficient for this project.

## 3. MySQL Server & Workbench
- **Download**: [MySQL Installer](https://dev.mysql.com/downloads/installer/).
- **Setup**: 
  - Create a database: `CREATE DATABASE student_assessment;`
  - Update `src/main/resources/application.properties` with your credentials.

## 4. Maven
- Maven is bundled with IntelliJ IDEA.
- To run from CLI: [Download Maven](https://maven.apache.org/download.cgi) and add to `Path`.

## 5. Running the Project
1. Clone the repository.
2. Open in IntelliJ (it will auto-import Maven dependencies).
3. Run `StudentLearningSystemApplication.java`.
