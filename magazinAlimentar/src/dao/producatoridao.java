package dao;

import jdbc.conectare;
import model.producatori;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class producatoridao {

    public List<producatori> readProducatori() {
        List<producatori> list = new ArrayList<>();
        String sql = "select * from producatori order by producatorid";

        try (Connection conn = conectare.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new producatori(
                        rs.getLong("producatorid"),
                        rs.getString("denumire"),
                        rs.getString("tara_origine"),
                        rs.getString("adresa")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }


    public void insertProducatori(producatori p) {
        String sql = "insert into producatori (denumire, tara_origine, adresa) values (?, ?, ?)";

        try (Connection conn = conectare.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getDenumire());
            ps.setString(2, p.getTara_origine());
            ps.setString(3, p.getAdresa());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public void updateProducatori(producatori p) {
        String sql = "update producatori set denumire=?, tara_origine=?, adresa=? where producatorid=?";

        try (Connection conn = conectare.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getDenumire());
            ps.setString(2, p.getTara_origine());
            ps.setString(3, p.getAdresa());
            ps.setLong(4, p.getProducatorid());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public void deleteProducatori(long id) {
        String sql = "delete from producatori where producatorid=?";

        try (Connection conn = conectare.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
