# JDBC

Basic Java JDBC query execution example.

## Compile

```bash
javac -d out src/main/java/org/example/JdbcQueryExecutor.java
```

## Run

```bash
java -cp out org.example.JdbcQueryExecutor "<jdbc-url>" "<username>" "<password>" "<sql-query>"
```

Example:

```bash
java -cp out org.example.JdbcQueryExecutor "jdbc:postgresql://localhost:5432/mydb" "user" "password" "SELECT id, name FROM users"
```