package Model;

import java.sql.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;



public class CLIENTDAO {

	public CLIENT findByEmail(String email) throws SQLException,ClassNotFoundException {
		Connection conn = ConnectionFactory.get();
		Statement stmt=conn.createStatement();
		ResultSet resultat =stmt.executeQuery("SELECT * from CLIENT where email='"+email+"'");
	    CLIENT c = null;
				{
			c= new CLIENT(resultat.getString(2),resultat.getString(3),0,null,null,null,null,null, null);
				}
		return c;
		// TODO Auto-generated constructor stub
	}


        // Méthode pour créer un nouveau client dans la base
      public boolean createClient(CLIENT client) {
    String query = "INSERT INTO client (nom, prenom, genre, dateN, categ, adresse, tel, email) " +
                   "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

    try (Connection conn = ConnectionFactory.get();
         PreparedStatement stmt = conn.prepareStatement(query)) {

        // Remplissage des paramètres
        stmt.setString(1, client.getNom());
        stmt.setString(2, client.getPrenom());
        stmt.setInt(3, client.getGenre());
        stmt.setDate(4, new java.sql.Date(client.getDateN().getTime()));
        stmt.setString(5, client.getCateg());
        stmt.setString(6, client.getAdresse());
        stmt.setString(7, client.getTel());
        stmt.setString(8, client.getEmail());

        // Exécution de la requête
        int result = stmt.executeUpdate();

        // Si au moins 1 ligne insérée → succès
        return result > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}
   }

