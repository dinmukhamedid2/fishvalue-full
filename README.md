# FishValue

Spring Boot application for managing fish product supply and sales.

## Requirements

- Java 21
- PostgreSQL
- Maven

## Database configuration

Create a PostgreSQL database named `fishvalue_db` and apply the schema in
`sql/01_schema.sql`. The demo data in `sql/02_seed_demo.sql` is optional.

Set `DB_PASSWORD` to the password for the PostgreSQL user before starting the
application. The username defaults to `postgres`; override it with
`DB_USERNAME` if needed.

On PowerShell:

```powershell
$env:DB_PASSWORD = "your-database-password"
mvn spring-boot:run
```
