package dao;

import jdbc.conectare;
import model.furnizare;
import model.furnizareview;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class furnizaredao {

    public List<furnizare> readFurnizare() {
        List<furnizare> list = new ArrayList<>();
        String sql = "select * from furnizare order by furnizareid";

        try (Connection conn = conectare.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new furnizare(
                        rs.getLong("furnizareid"),
                        rs.getLong("producatorid"),
                        rs.getLong("produsid"),
                        rs.getFloat("pret"),
                        rs.getDate("data_livrare")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }


    public void insertFurnizare(furnizare f) {
        String sql = "INSERT into furnizare (producatorid, produsid, pret, data_livrare) values (?, ?, ?, ?)";

        try (Connection conn = conectare.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, f.getProducatorid());
            ps.setLong(2, f.getProdusid());
            ps.setFloat(3, f.getPret());
            ps.setDate(4, f.getData_livrare());
            ps.executeUpdate();
            
            System.out.println("✔ Inserare reușită în baza de date");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public void updateFurnizare(furnizare f) {
        String sql = "update furnizare set producatorid=?, produsid=?, pret=?, data_livrare=? where furnizareid=?";

        try (Connection conn = conectare.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, f.getProducatorid());
            ps.setLong(2, f.getProdusid());
            ps.setFloat(3, f.getPret());
            ps.setDate(4, f.getData_livrare());
            ps.setLong(5, f.getFurnizareid());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public void deleteFurnizare(long id) {
        String sql = "delete from furnizare where furnizareid=?";

        try (Connection conn = conectare.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public List<furnizareview> readFurnizareView() {
        List<furnizareview> list = new ArrayList<>();

        String sql = """
            SELECT f.furnizareid,
                   pr.denumire as producator,
                   p.denumire as produs,
                   f.pret,
                   f.data_livrare
            FROM furnizare f
            JOIN producatori pr ON f.producatorid = pr.producatorid
            JOIN produsalimentar p ON f.produsid = p.produsid;
        """;

        try (Connection conn = conectare.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new furnizareview(
                    rs.getLong("furnizareid"),
                    rs.getString("producator"),
                    rs.getString("produs"),
                    rs.getFloat("pret"),
                    rs.getDate("data_livrare")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}