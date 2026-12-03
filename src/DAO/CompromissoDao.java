package DAO;

import entidades.Compromisso;
import entidades.Contato;
import entidades.Local;
import interfaces.ICRUDcompromisso;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.sql.Time;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import utils.ConectaDB;

public class CompromissoDao implements ICRUDcompromisso {

    @Override
    public Compromisso inserir(Compromisso cp) {
        try {
            String sql = "insert into tb_compromissos(contato_id, local_id, data, hora, observacao) values(?,?,?,?,?)";
            PreparedStatement stm = ConectaDB.getConexao().prepareStatement(sql);
            stm.setInt(1, cp.getContato().getId());
            stm.setInt(2, cp.getLocal().getId());
            stm.setDate(3, Date.valueOf(cp.getData()));
            stm.setTime(4, Time.valueOf(cp.getHora()));
            stm.setString(5, cp.getObservacao());
            stm.execute();
            return cp;
        } catch (SQLException | IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage());
            return null;
        }
    }

    @Override
    public Compromisso alterar(Compromisso cp) {
        try {
            String sql = "update tb_compromissos set contato_id=?, local_id=?, data=?, hora=?, observacao=? where id=?";
            PreparedStatement stm = ConectaDB.getConexao().prepareStatement(sql);
            stm.setInt(1, cp.getContato().getId());
            stm.setInt(2, cp.getLocal().getId());
            stm.setDate(3, Date.valueOf(cp.getData()));
            stm.setTime(4, Time.valueOf(cp.getHora()));
            stm.setString(5, cp.getObservacao());
            stm.setInt(6, cp.getId());
            stm.executeUpdate();
            return cp;
        } catch (SQLException | IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage());
            return null;
        }
    }

    @Override
    public void deletar(int id) {
        try {
            String sql = "delete from tb_compromissos where id=?";
            PreparedStatement stm = ConectaDB.getConexao().prepareStatement(sql);
            stm.setInt(1, id);
            stm.executeUpdate();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage());
        }
    }

    @Override
    public Compromisso consultar(int id) {
        Compromisso cp = null;
        try {
            String sql = "select * from tb_compromissos where id=?";
            PreparedStatement stm = ConectaDB.getConexao().prepareStatement(sql);
            stm.setInt(1, id);
            ResultSet rs = stm.executeQuery();

            if (rs.next()) {
                cp = montarCompromisso(rs);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage());
        }
        return cp;
    }

    @Override
    public List<Compromisso> consultar() {
        List<Compromisso> compromissos = new ArrayList<>();
        try {
            String sql = "select * from tb_compromissos order by data, hora";
            PreparedStatement stm = ConectaDB.getConexao().prepareStatement(sql);
            ResultSet rs = stm.executeQuery();

            while (rs.next()) {
                compromissos.add(montarCompromisso(rs));
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage());
        }
        return compromissos;
    }

    private Compromisso montarCompromisso(ResultSet rs) throws SQLException {
        Compromisso cp = new Compromisso();
        cp.setId(rs.getInt("id"));
        cp.setContato(new ContatoDao().consultar(rs.getInt("contato_id")));
        cp.setLocal(new LocalDao().consultar(rs.getInt("local_id")));
        cp.setData(rs.getDate("data").toString());
        cp.setHora(rs.getTime("hora").toString());
        cp.setObservacao(rs.getString("observacao"));
        return cp;
    }
}
