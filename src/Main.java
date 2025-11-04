import java.sql.SQLException;
import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Database db = null;

        try
        {
            db = Database.getInstance();
        } catch (SQLException ex)
        {
            System.err.println("Error: " + ex.getMessage());
            System.exit(-1);
        }

        API api = new API();

        //System.out.println(api.getPokemon("bulbasaur"));

        Scanner scanner = new Scanner(System.in);
        System.out.println("Comando (get/insert/update/delete): ");
        String comando = scanner.nextLine().trim().toLowerCase();

        switch (comando.toLowerCase())
        {
            case "insert" ->
            {
                System.out.println("Inserisci nome Pokémon: ");
                Pokemon p = api.getPokemon(scanner.nextLine().trim());
                if (p == null) {
                    System.err.println("Pokémon non trovato!");
                    break;
                }
                db.insert(p);
                System.out.println("Pokémon aggiunto con successo!");
            }
            case "get" -> db.getAll();
            case "update" ->
            {
                System.out.println("Inserisci nome Pokémon da aggiornare: ");
                Pokemon p = api.getPokemon(scanner.nextLine().trim());
                if (p == null) {
                    System.err.println("Pokémon non trovato!");
                    break;
                }
                db.update(p);
                System.out.println("Pokémon aggiornato con successo!");
            }
            case "delete" ->
            {
                System.out.println("Inserisci ID Pokémon da eliminare: ");
                int id = Integer.parseInt(scanner.nextLine());
                db.delete(id);
                System.out.println("Pokémon eliminata con successo!");
            }
            default -> System.out.println("Comando non riconosciuto");
        }

        scanner.close();
    }
}