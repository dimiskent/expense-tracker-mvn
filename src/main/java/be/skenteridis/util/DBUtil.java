package be.skenteridis.util;

import org.apache.commons.dbcp2.BasicDataSource;

import java.sql.Connection;
import java.sql.SQLException;

public class DBUtil {
    private static final BasicDataSource dataSource = new BasicDataSource();
    static {
        dataSource.setUrl(ConfigManager.get("db.url"));
        dataSource.setUsername(ConfigManager.get("db.user"));
        dataSource.setPassword(ConfigManager.get("db.password"));
        dataSource.setMaxIdle(5);
        dataSource.setMinIdle(2);
        dataSource.setMaxTotal(10);
    }
    public static Connection get() throws SQLException {
        return dataSource.getConnection();
    }
}
