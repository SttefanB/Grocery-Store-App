package dao;

import jdbc.conectare;
import model.utilizatori;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class utilizatoridao {

    public void insertUtilizator(utilizatori u) {
        String sql = "insert into utilizatori (email, parola, rol) values (?, ?, ?)";
        try (Connection conn = conectare.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, u.getemail());
            ps.setString(2, u.getparola());
            ps.setString(3, u.getrol().name());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public List<utilizatori> readUtilizatori() {
        List<utilizatori> list = new ArrayList<>();
        String sql = "select * from utilizatori";
        try (Connection conn = conectare.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
            	String rolText=rs.getString("rol");
            	utilizatori.rol rol=utilizatori.rol.valueOf(rolText);
                list.add(new utilizatori(
                        rs.getLong("userid"),
                        rs.getString("email"),
                        rs.getString("parola"),
                        rol
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    public void updateUtilizator(utilizatori u) {
        String sql = "update utilizatori set email = ?, parola = ?, rol = ? where userid = ?";
        try (Connection conn = conectare.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, u.getemail());
            ps.setString(2, u.getparola());
            ps.setString(3, u.getrol().name());
            ps.setLong(4, u.getuserid());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void deleteUtilizator(long id) {
        String sql = "delete from utilizatori where userid = ?";
        try (Connection conn = conectare.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public utilizatori findByEmail(String email) {
        String sql = "select * from utilizatori where email = ?";
        try (Connection conn = conectare.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
            	String rolText=rs.getString("rol");
            	utilizatori.rol rol=utilizatori.rol.valueOf(rolText);
                return new utilizatori(
                        rs.getLong("userid"),
                        rs.getString("email"),
                        rs.getString("parola"),
                        rol
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
   public utilizatori login(String email, String parola) {
	   String sql = "select * from utilizatori where email = ? and parola = ?";
       try (Connection conn = conectare.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

           ps.setString(1, email);
           ps.setString(2, parola);
           ResultSet rs = ps.executeQuery();

           if (rs.next()) {
               String rolText = rs.getString("rol");
               utilizatori.rol rol = utilizatori.rol.valueOf(rolText);

               return new utilizatori(
                       rs.getLong("userid"),
                       rs.getString("email"),
                       rs.getString("parola"),
                       rol
               );
           }

       } catch (SQLException e) {
           e.printStackTrace();
       }
       return null;
   }
   }
