package jdbc;

import  java.sql.*;

import javax.swing.*;
import java.awt.*;

public class NomeEspCnsltDAO {
    public void select(JPanel telaBotao){
        int idEspTR = 0;
        String nomeCientTR = null;
        String nomePopulTR = null;

        String sql = "SELECT id_especime, nome_cientifico, nome_popular FROM especime";

        Connection conexao = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conexao = Conexao.getInstancia().conectar();
            stmt = conexao.prepareStatement(sql);
            rs = stmt.executeQuery();

            while (rs.next()) {
            idEspTR = rs.getInt("id_especime");

            nomeCientTR = rs.getString("nome_cientifico");

            nomePopulTR = rs.getString("nome_popular");

            JButton botaoDados = new JButton(idEspTR + " --- " + nomeCientTR + " --- " + nomePopulTR);
            botaoDados.setForeground(Color.BLACK);
            botaoDados.setBackground(Color.GRAY);

            telaBotao.add(botaoDados);
            
        }

        } catch (Exception e) {
             e.printStackTrace();
        }

    }
}
