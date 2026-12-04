package jdbc;

import  java.sql.*;

import javax.swing.*;

import br.edu.ifpr.view.TelaReino;

import java.awt.*;

public class NomeEspCnsltDAO {
    public void select(JPanel telaBotao){
        int idEspTR = 0;
        String nomeCientTR = null;
        String nomePopulTR = null;

        TelaReino associaBoolAnim = new TelaReino();
        boolean animal = associaBoolAnim.getBool();

        String sqlA = "SELECT id_especime, nome_cientifico, nome_popular FROM especime_animal INNER JOIN especime ON " + 
        "especime_animal.id_especime_An = especime.id_especime";

        String sqlP = "SELECT id_especime, nome_cientifico, nome_popular FROM especime_planta INNER JOIN especime ON " +
        "especime_planta.id_especime_Pl = especime.id_especime";

        Connection conexao = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conexao = Conexao.getInstancia().conectar();
            if(animal == true){
             stmt = conexao.prepareStatement(sqlA);
            }else{
                stmt = conexao.prepareStatement(sqlP);
            }
            rs = stmt.executeQuery();

            while (rs.next()) {
            idEspTR = rs.getInt("id_especime");

            nomeCientTR = rs.getString("nome_cientifico");

            nomePopulTR = rs.getString("nome_popular");

            JButton botaoDados = new JButton(idEspTR + " --- " + nomeCientTR + " --- " + nomePopulTR);
            botaoDados.setMaximumSize(new Dimension(Integer.MAX_VALUE, botaoDados.getPreferredSize().height));
            if(animal == true){
            botaoDados.setForeground(Color.BLACK);
            botaoDados.setBackground(Color.RED);
            }else{
            botaoDados.setForeground(Color.BLACK);
            botaoDados.setBackground(Color.GREEN);
            }


            telaBotao.add(botaoDados);
            
        }

        } catch (Exception e) {
             e.printStackTrace();
        }

    }
}