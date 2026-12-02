package view;

import javax.swing.*;

import jdbc.NomeEspCnsltDAO;

import java.awt.*;

public class TelaRegistrados {
    public static void main(String[] args){

        JFrame janelaBotoes = new JFrame();
        JPanel telaBotoes = new JPanel();
            telaBotoes.setLayout(new BoxLayout(telaBotoes, BoxLayout.Y_AXIS));
     
        JScrollPane rolaTela = new JScrollPane(telaBotoes);

        NomeEspCnsltDAO daoBtns = new NomeEspCnsltDAO();
        daoBtns.select(telaBotoes);

        janelaBotoes.add(rolaTela);

        janelaBotoes.setSize(400, 600);
        janelaBotoes.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janelaBotoes.setLocationRelativeTo(null);
        janelaBotoes.setVisible(true);
    }
}
