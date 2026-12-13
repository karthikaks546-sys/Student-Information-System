# Student Information Web Application
Java Servlets + JSP + HTML/CSS + MySQL (JDBC) on Apache Tomcat 9.

## Folder structure
```
StudentInfoApp/
├── pom.xml                         Maven build file (builds the WAR)
├── database/
│   └── schema.sql                  Creates database, table and sample data
└── src/main/
    ├── java/com/college/
    │   ├── model/Student.java      Student data class (fields + getters/setters)
    │   ├── util/DBConnection.java  JDBC connection to MySQL  <-- edit user/password
    │   ├── util/HtmlUtil.java      Escapes text before showing it in HTML
    │   ├── dao/StudentDAO.java     All SQL: add, view, update, delete
    │   └── servlet/StudentServlet.java  Controller: receives requests, calls DAO, opens JSPs
    └── webapp/
        ├── index.jsp               Redirects to /students
        ├── student-list.jsp        Table of all students (View + Edit/Delete buttons)
        ├── student-form.jsp        Registration form (used for Add and Update)
        ├── css/style.css           Styling
        └── WEB-INF/web.xml         Deployment descriptor
```
Flow: Browser -> StudentServlet -> StudentDAO -> MySQL, then the servlet forwards the result to a JSP.

## Software needed
- JDK 11 or newer
- Apache Tomcat 9.x (use 9, NOT 10 - Tomcat 10 uses a different package name `jakarta.servlet`)
- MySQL Server 8 + MySQL Workbench (or command line)
- Maven (Option A) OR Eclipse IDE for Enterprise Java (Option B)

## Step 1: Create the database
1. Open MySQL Workbench, connect to your server.
2. Open `database/schema.sql` and run it (lightning icon).
3. Check: `USE student_db; SELECT * FROM students;` shows 2 sample rows.

## Step 2: Set your MySQL username/password
Open `src/main/java/com/college/util/DBConnection.java` and change:
```java
private static final String USER = "root";
private static final String PASSWORD = "root";   // your MySQL password
```

## How Java connects to MySQL (JDBC)
1. Add the MySQL Connector/J JAR (the JDBC driver) to the project (`WEB-INF/lib`; Maven does this for you).
2. `Class.forName("com.mysql.cj.jdbc.Driver")` loads the driver.
3. `DriverManager.getConnection(url, user, password)` opens the connection.
   URL format: `jdbc:mysql://localhost:3306/student_db`
4. `PreparedStatement` runs SQL with `?` placeholders (safe against SQL injection).
5. `ResultSet` reads rows returned by SELECT.
6. try-with-resources closes the connection automatically.

## Step 3A: Build and run with Maven (easiest)
1. Open a terminal in the `StudentInfoApp` folder and run:
   `mvn clean package`
2. This creates `target/StudentInfoApp.war`.
3. Copy the WAR into Tomcat's `webapps` folder.
4. Start Tomcat: run `bin/startup.bat` (Windows) or `bin/startup.sh` (Linux/Mac).
5. Open http://localhost:8080/StudentInfoApp/

## Step 3B: Run with Eclipse (no Maven)
1. File > New > Dynamic Web Project, name it `StudentInfoApp`, target runtime Apache Tomcat 9, tick "Generate web.xml".
2. Copy `src/main/java/com` into the project's `src/main/java` (Java Resources > src).
3. Copy everything inside `src/main/webapp` into the project's `webapp` (WebContent) folder, replacing web.xml.
4. Download `mysql-connector-j-8.0.33.jar` from https://dev.mysql.com/downloads/connector/j/ (Platform Independent) and put it in `webapp/WEB-INF/lib`.
5. Right click project > Run As > Run on Server > Tomcat 9 > Finish.
6. Open http://localhost:8080/StudentInfoApp/

## Using the app
- Add: click "+ Add New Student", fill the form, click Register.
- View: the home page shows all students in a table.
- Update: click Edit, change details, click Update (Student ID cannot be changed).
- Delete: click Delete and confirm.

## Common errors
| Error | Fix |
|-------|-----|
| `MySQL JDBC Driver not found` | Connector JAR missing from `WEB-INF/lib` (Eclipse) - add it |
| `Access denied for user 'root'` | Wrong password in DBConnection.java |
| `Unknown database 'student_db'` | Run schema.sql first |
| `Communications link failure` | MySQL service is not running |
| HTTP 404 | Check URL spelling `/StudentInfoApp/` and that Tomcat deployed the WAR |
| `javax.servlet` not found | Add Tomcat 9 as the project's runtime (Eclipse) |
| Page shows "Student ID or USN already exists" | IDs and USNs must be unique |
