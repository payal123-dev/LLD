package ObjectPoolDesignPattern;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection {

    Connection mySQLConnection;

    public DbConnection()
    {
        try {
            mySQLConnection=DriverManager.getConnection("jdbc:mysql://localhost:3306/DB","root","root");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }


}
