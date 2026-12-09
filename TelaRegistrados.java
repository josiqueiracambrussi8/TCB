package view;

import javax.swing.*;

import jdbc.NomeEspCnsltDAO;

import java.awt.*;

public class TelaRegistrados {
    public TelaRegistrados() {
        
    }

    public void telaRegistrados(){

        JFrame janelaBotoes = new JFrame();
        JPanel telaBotoes = new JPanel();
            telaBotoes.setLayout(new BoxLayout(telaBotoes, BoxLayout.Y_AXIS));

        NomeEspCnsltDAO daoBtns = new NomeEspCnsltDAO();
        daoBtns.select(telaBotoes);

        JScrollPane rolaTela = new JScrollPane(telaBotoes);

        janelaBotoes.add(rolaTela);

        janelaBotoes.setSize(400, 600);
        janelaBotoes.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janelaBotoes.setLocationRelativeTo(null);
        janelaBotoes.setVisible(true);
    }
}