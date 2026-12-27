# Employee Management System

Employee registration, login, and a welcome page listing all registered employees.

**Built with:** Java 17, Spring MVC 7, Hibernate 7, JSP, MySQL 9, Tomcat 11

## How to run
1. Create the `employee_management` database, the `employees` table (see the `database` folder) and a MySQL user named `employee_app`.
2. Set the environment variable `EMPLOYEE_DB_PASSWORD` to that user's password.
3. Run `mvn clean package`.
4. Copy `target/employee-management-system.war` to Tomcat's `webapps` folder and start Tomcat.
5. Open http://localhost:8080/employee-management-system/ (change the port if your Tomcat uses another one).