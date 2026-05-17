package de.iu.ghostnetfishing.config;

import jakarta.annotation.sql.DataSourceDefinition;
import jakarta.enterprise.context.ApplicationScoped;


@DataSourceDefinition(
    name = "java:app/jdbc/ghostnetDS",
    className = "com.mysql.cj.jdbc.MysqlDataSource",
    url = "jdbc:mysql://localhost:3306/ghostnet?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true",
    user = "root",
    password = ""
)
@ApplicationScoped
public class DatabaseConfig {
    // Diese Klasse dient dazu, WildFly auf die MySQL-Datenquelle zu verweisen.
}
