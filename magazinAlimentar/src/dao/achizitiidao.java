package dao;

import jdbc.conectare;
import model.achizitii;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.achizitiiview;


public class achizitiidao {

    public List<achizitii> readAchizitii() {
        List<achizitii> list = new ArrayList<>();
        String sql = "select * from achizitii order by achizitieid";

        try (Connection conn = conectare.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new achizitii(
                        rs.getLong("achizitieid"),
                        rs.getLong("clientid"),
                        rs.getLong("produsid"),
                        rs.getDate("data_achizitie"),
                        rs.getInt("cantitate")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }


    public void insertAchizitii(achizitii a) {
        String sql = "insert into achizitii (clientid, produsid, data_achizitie, cantitate) values (?, ?, ?, ?)";

        try (Connection conn = conectare.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, a.getclientid());
            ps.setLong(2, a.getprodusid());
            ps.setDate(3, a.getdata_achizitie());
            ps.setInt(4, a.getcantitate());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public void updateAchizitii(achizitii a) {
        String sql = "update achizitii set clientid=?, produsid=?, data_achizitie=?, cantitate=? where achizitieid=?";

        try (Connection conn = conectare.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, a.getclientid());
            ps.setLong(2, a.getprodusid());
            ps.setDate(3, a.getdata_achizitie());
            ps.setInt(4, a.getcantitate());
            ps.setLong(5, a.getachizitieid());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public void deleteAchizitii(long id) {
        String sql = "delete from achizitii where achizitieid=?";

        try (Connection conn = conectare.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public List<achizitiiview> readAchizitiiView() {

        List<achizitiiview> lista = new ArrayList<>();

        String sql = """
            SELECT a.achizitieid,
                   CONCAT(c.nume, ' ', c.prenume) AS client,
                   p.denumire AS produs,
                   a.data_achizitie,
                   a.cantitate
            FROM achizitii a
            JOIN clienti c ON a.clientid = c.clientid
            JOIN produsalimentar p ON a.produsid = p.produsid
        """;

        try (Connection con = conectare.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(new achizitiiview(
                        rs.getLong("achizitieid"),
                        rs.getString("client"),
                        rs.getString("produs"),
                        rs.getDate("data_achizitie"),
                        rs.getInt("cantitate")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }
}