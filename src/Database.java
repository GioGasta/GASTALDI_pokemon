import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.*;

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

    // CREATE
    public void insert(Pokemon pokemon) {
        String query = "INSERT OR REPLACE INTO pokemon(id, nome, tipo1, tipo2) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, pokemon.id);
            stmt.setString(2, pokemon.name);
            stmt.setString(3, pokemon.types.get(0).getType().getName());
            stmt.setString(4, pokemon.types.size() > 1 ? pokemon.types.get(1).getType().getName() : null);
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Errore nell'inserimento: " + e.getMessage());
        }
    }

    // READ
    public void getAll() {
        String query = "SELECT * FROM pokemon";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                System.out.printf("%d | %s | %s | %s%n",
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("tipo1"),
                        rs.getString("tipo2"));
            }
        } catch (SQLException e) {
            System.err.println("Errore nella lettura: " + e.getMessage());
        }
    }

    // UPDATE
    public void update(Pokemon pokemon) {
        String query = "UPDATE pokemon SET nome=?, tipo1=?, tipo2=? WHERE id=?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, pokemon.name);
            stmt.setString(2, pokemon.types.get(0).getType().getName());
            stmt.setString(3, pokemon.types.size() > 1 ? pokemon.types.get(1).getType().getName() : null);
            stmt.setInt(4, pokemon.id);
            int rows = stmt.executeUpdate();
            if (rows == 0) System.out.println("Nessun Pokémon aggiornato (id non trovato)");
        } catch (SQLException e) {
            System.err.println("Errore nell'update: " + e.getMessage());
        }
    }

    // DELETE
    public void delete(int id) {
        String query = "DELETE FROM pokemon WHERE id=?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setInt(1, id);
            int rows = stmt.executeUpdate();
            if (rows == 0) System.out.println("Nessun Pokémon eliminato (id non trovato)");
        } catch (SQLException e) {
            System.err.println("Errore nella cancellazione: " + e.getMessage());
        }
    }
}
