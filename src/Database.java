import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database
{
    Connection connection;
    private static Database instance;

    private Database() throws SQLException
    {
        String url = "jdbc:sqlite:database/pokemon.db";
        connection = DriverManager.getConnection(url);
        System.out.println("Connected to database successfully");
    }

    public static Database getInstance() throws SQLException
    {
        if (instance == null)
        {
            instance = new Database();
        }
        return instance;
    }
}
