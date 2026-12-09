package jdbc;

import  java.sql.*;

import javax.swing.*;

import view.TelaConsulta;
import view.TelaReino;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class NomeEspCnsltDAO {
//    static int id = 0;

 //   public static int getId(){
   //     return id;
    //}

    public void select(JPanel telaBotao){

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
            int idEspTR = rs.getInt("id_especime");
            
            String nomeCientTR = rs.getString("nome_cientifico");

            String nomePopulTR = rs.getString("nome_popular");

            JButton botaoDados = new JButton(idEspTR + " --- " + nomeCientTR + " --- " + nomePopulTR);
            botaoDados.setMaximumSize(new Dimension(Integer.MAX_VALUE, botaoDados.getPreferredSize().height));
            if(animal == true){
            botaoDados.setForeground(Color.BLACK);
            botaoDados.setBackground(Color.RED);
            }else{
            botaoDados.setForeground(Color.BLACK);
            botaoDados.setBackground(Color.GREEN);
            }

            final int idAtual = idEspTR;

            botaoDados.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    TelaConsulta telaConsulta = new TelaConsulta();
                    telaConsulta.telaDados(idAtual);
                }
            });

            telaBotao.add(botaoDados);
            
        }

        } catch (Exception e) {
             e.printStackTrace();
        }

    }
}