package com.weg.HelloWorld.Repository;

import com.weg.HelloWorld.model.Usuario;
import com.weg.HelloWorld.utils.Conexao;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

@Repository
public class HelloWorldRepository {
    public Usuario getNome(int id) throws SQLException {
        String query = "select id, nome, idade from Usuario where id = ?";

        try(Connection conn = Conexao.conectar();
        var stmt = conn.prepareStatement(query)){
            stmt.setInt(1,id);

            ResultSet rs = stmt.executeQuery();

            if(rs.next()){
                return new Usuario(rs.getInt("id"),rs.getString("nome"), rs.getInt("idade"));
            }
            return null;
        }
    }
    public Usuario addUser(Usuario user) throws SQLException{
        String query = "insert into Usuario(nome, idade) values (?,?)";

        try(Connection conn = Conexao.conectar();
        var stmt = conn.prepareStatement(query)){

            stmt.setString(1, user.getNome());
            stmt.setInt(2, user.getIdade());
            stmt.executeUpdate();

            return user;
            }
        }
        public String dltUser(int id) throws SQLException{
        String query = "delete from Usuario where id = ?";

        try(Connection conn = Conexao.conectar();
        var stmt = conn.prepareStatement(query)){
            stmt.setInt(1, id);
            stmt.executeUpdate();

            return "Successfully deleted!";
        }
        }

        public Usuario updUser(Usuario user, int id) throws SQLException{
        String query = "update Usuario set nome = ?, idade = ? where id = ?";

        try(Connection conn = Conexao.conectar();
        var stmt = conn.prepareStatement(query)){
            stmt.setString(1, user.getNome());
            stmt.setInt(2,user.getIdade());
            stmt.setInt(3, id);
            stmt.executeUpdate();

            return user;
        }
        }
    }


