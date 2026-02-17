package dao;

import jdbc.conectare;
import model.produsalimentar;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class produsalimentardao {

    public List<produsalimentar> readProduse() {
        List<produsalimentar> list = new ArrayList<>();
        String sql = "select * from produsalimentar order by produsid";

        try (Connection conn = conectare.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new produsalimentar(
                        rs.getLong("produsid"),
                        rs.getString("denumire"),
                        rs.getDate("data_producere"),
                        rs.getDate("data_expirare")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }


    public void insertProdus(produsalimentar p) {
        String sql = "insert into produsalimentar (denumire, data_producere, data_expirare) values (?, ?, ?)";

        try (Connection conn = conectare.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getDenumire());
            ps.setDate(2, p.getData_producere());
            ps.setDate(3, p.getData_expirare());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public void updateProdus(produsalimentar p) {
        String sql = "update produsalimentar SET denumire=?, data_producere=?, data_expirare=? where produsid=?";

        try (Connection conn = conectare.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getDenumire());
            ps.setDate(2, p.getData_producere());
            ps.setDate(3, p.getData_expirare());
            ps.setLong(4, p.getProdusid());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public void deleteProdus(long id) {
        String sql = "delete from produsalimentar where produsid=?";

        try (Connection conn = conectare.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}