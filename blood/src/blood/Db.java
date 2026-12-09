package blood;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/** Opens MySQL connections using the settings in db.properties (kept out of git). */
final class Db {
    private Db() {
    }

    static Connection connect() throws IOException, SQLException {
        Properties config = new Properties();
        try (InputStream in = Db.class.getResourceAsStream("db.properties")) {
            if (in == null) {
                throw new IOException("db.properties not found in src/blood. "
                        + "Copy db.properties.example to db.properties and set your MySQL password.");
            }
            config.load(in);
        }
        return DriverManager.getConnection(
                config.getProperty("url"), config.getProperty("user"), config.getProperty("password"));
    }
}
