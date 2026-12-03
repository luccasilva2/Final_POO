package DAO;

import entidades.Local;
import interfaces.ICRUDlocal;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import utils.ConectaDB;

public class LocalDao implements ICRUDlocal {

    @Override
    public Local inserir(Local lc) {
        try {
            String sql = "insert into tb_locais(nome, endereco, responsavel, celular, email)values(?,?,?,?,?)";

            PreparedStatement stm = ConectaDB.getConexao().prepareStatement(sql);

            stm.setString(1, lc.getNome());
            stm.setString(2, lc.getEndereco());
            stm.setString(3, lc.getResponsavel());
            stm.setString(4, lc.getCelular());
            stm.setString(5, lc.getEmail());

            stm.execute();

            return lc;

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage());
            return null;
        }
    }

    @Override
    public Local alterar(Local lc) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void deletar(int id) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Local consultar(int id) {

        Local lc = new Local();

        try {
            String sql = "select * from tb_locais where id = ?";

            PreparedStatement stm = ConectaDB.getConexao().prepareStatement(sql);

            stm.setInt(1, id);

            ResultSet rs = stm.executeQuery();

            if (rs.next()) {
                lc.setId(rs.getInt("id"));
                lc.setNome(rs.getString("nome"));
                lc.setEndereco(rs.getString("endereco"));
                lc.setResponsavel(rs.getString("responsavel"));
                lc.setCelular(rs.getString("celular"));
                lc.setEmail(rs.getString("email"));
            }

        } catch (SQLException ex) {
            throw new RuntimeException(ex.getMessage());
        }

        return lc;
    }

    @Override
    public List<Local> consultar() {

        List<Local> locais = new ArrayList<>();

        try {
            String sql = "select * from tb_locais";

            PreparedStatement stm = ConectaDB.getConexao().prepareStatement(sql);

            ResultSet rs = stm.executeQuery();

            while (rs.next()) {

                Local lc = new Local();

                lc.setId(rs.getInt("id"));
                lc.setNome(rs.getString("nome"));
                lc.setEndereco(rs.getString("endereco"));
                lc.setResponsavel(rs.getString("responsavel"));
                lc.setCelular(rs.getString("celular"));
                lc.setEmail(rs.getString("email"));

                locais.add(lc);
            }

        } catch (SQLException ex) {
            throw new RuntimeException(ex.getMessage());
        }

        return locais;
    }

}