package view;

import javax.swing.*;

import jdbc.NomeEspCnsltDAO;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TelaRegistrados {
    public TelaRegistrados() {
        
    }

    public void telaRegistrados(){

        JFrame janelaBotoes = new JFrame();
        JPanel telaBotoes = new JPanel();
            telaBotoes.setLayout(new BoxLayout(telaBotoes, BoxLayout.Y_AXIS));

            JButton botaoVolta = new JButton("VOLTAR");

            botaoVolta.setForeground(Color.BLACK);
            botaoVolta.setBackground(Color.MAGENTA);

            telaBotoes.add(botaoVolta, BorderLayout.SOUTH);

        NomeEspCnsltDAO daoBtns = new NomeEspCnsltDAO();
        daoBtns.select(telaBotoes);

        JScrollPane rolaTela = new JScrollPane(telaBotoes);

        janelaBotoes.add(rolaTela);

        janelaBotoes.setSize(400, 600);
        janelaBotoes.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janelaBotoes.setLocationRelativeTo(null);
        janelaBotoes.setVisible(true);

        botaoVolta.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                TelaEscolha telaEscolhaVoltar = new TelaEscolha();
                telaEscolhaVoltar.telaEscolha();
                janelaBotoes.dispose();
            }
            
        });
    }

}