package dao;

import jdbc.conectare;
import model.clienti;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class clientidao {

  
    public List<clienti> readClienti() {
        List<clienti> list = new ArrayList<>();
        String sql = "select * from clienti order by clientid";

        try (Connection conn = conectare.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new clienti(
                        rs.getLong("clientid"),
                        rs.getString("nume"),
                        rs.getString("prenume"),
                        rs.getString("adresa")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

  
    public void insertClient(clienti c) {
        String sql = "insert into clienti (nume, prenume, adresa) values (?, ?, ?)";

        try (Connection conn = conectare.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, c.getNume());
            ps.setString(2, c.getPrenume());
            ps.setString(3, c.getAdresa());
            ps.executeUpdate();

            System.out.println("Client adăugat cu succes!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    
    public void updateClient(clienti c) {
        String sql = "update clienti set nume = ?, prenume = ?, adresa = ? where clientid = ?";

        try (Connection conn = conectare.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, c.getNume());
            ps.setString(2, c.getPrenume());
            ps.setString(3, c.getAdresa());
            ps.setLong(4, c.getClientid());
            ps.executeUpdate();

            System.out.println("Client actualizat cu succes!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Șterge un client după ID
     */
    public void deleteClient(long clientid) {
        String sql = "delete from clienti where clientid = ?";

        try (Connection conn = conectare.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, clientid);
            ps.executeUpdate();

            System.out.println("Client șters cu succes!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}