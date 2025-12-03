package org.pi.Config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
<<<<<<< HEAD
import io.github.cdimascio.dotenv.Dotenv;

import javax.sql.DataSource;
import java.util.concurrent.TimeUnit;
=======
import javax.sql.DataSource;
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8


public class DBconfig {
    private static HikariDataSource dataSource;

    public static DataSource getDataSource() {
        if (dataSource == null) {
<<<<<<< HEAD
            Dotenv dotenv = Dotenv.load();

            String host = dotenv.get("DB_HOST");
            String port = dotenv.get("DB_PORT");
            String dbName = dotenv.get("DB_NAME");
            String user = dotenv.get("DB_USER");
            String password = dotenv.get("DB_PASSWORD");
=======
            String host = "localhost";
            String port = "3306";
            String user = "mariana";
            String dbName = "glamsoft";
            String username = "root";
            String password = "1234";
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
            String url = "jdbc:mysql://" + host + ":" + port + "/" + dbName;

            HikariConfig conf = new HikariConfig();
            conf.setJdbcUrl(url);
            conf.setUsername(user);
            conf.setPassword(password);
            conf.setDriverClassName("com.mysql.cj.jdbc.Driver");

<<<<<<< HEAD
            // --- OPTIMIZACIÓN RECOMENDADA ---
            // Establece el tiempo máximo de vida de una conexión a 29 minutos.
            // Esto previene errores de "connection closed" si MySQL cierra conexiones inactivas.
            conf.setMaxLifetime(TimeUnit.MINUTES.toMillis(29));

=======
>>>>>>> d0907dd023d36bbc15687e9008df263cf20d01b8
            dataSource = new HikariDataSource(conf);
        }
        return dataSource;
    }

}