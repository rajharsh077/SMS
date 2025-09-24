# UMS (JDBC + MySQL, Maven)

This is your University Management System migrated to **pure JDBC** with a **Maven** structure and **MySQL** backend.

## Run locally

1. Install Java 17+ and Maven.
2. Create schema and seed data in MySQL:
   ```sql
   SOURCE src/main/resources/schema.sql;
   SOURCE src/main/resources/seed.sql;
   ```
3. Update `src/main/resources/application.properties` with your MySQL credentials.
4. Build & run:
   ```bash
   mvn -q -DskipTests package
   java -jar target/ums-jdbc-mysql-1.0.0.jar
   ```

Default admin: `admin` / `admin123`.

## Notes
- Models: `ums.models.*`
- DAO (JDBC): `ums.dao.*`
- Services: `ums.services.*`
- App entry: `ums.app.Main`


java -jar "c:\Users\rajha\OneDrive\Desktop\SMS\target\ums-jdbc-mysql-1.0.0-jar-with-dependencies.jar"