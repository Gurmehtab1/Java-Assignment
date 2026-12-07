# Assignment Two - Java Programming

All submission files are placed directly in the repository root (no folders).

## Topics covered
- Inter-thread communication: wait(), notifyAll(), guarded blocks, producer-consumer
- JDBC connection, DriverManager, URL
- Statement and PreparedStatement
- CRUD and ResultSet processing
- Lambda expressions, functional interfaces, method references
- Stream API operations

## Requirements
- JDK 17 or newer
- MySQL Server
- MySQL Connector/J JAR

## Setup
1. Run `schema.sql` in MySQL Workbench.
2. In `DBConnection.java`, set DB_URL, DB_USER, and DB_PASSWORD for your MySQL setup.
3. Download MySQL Connector/J and put its JAR beside these files.

## Compile and run on Windows
Open PowerShell in this directory and run (change the JAR filename if needed):

```powershell
mkdir bin
javac -cp ".;mysql-connector-j-9.2.0.jar" -d bin *.java
java -cp "bin;mysql-connector-j-9.2.0.jar" com.assignmenttwo.Main
```

Upload these files to the root of your GitHub repository. Do not upload your real database password or the Connector/J JAR.
