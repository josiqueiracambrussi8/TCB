package view;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

public class TelaEscolha {
    public TelaEscolha() {

    }

    public void telaEscolha() {
    JFrame janelaEscolha = new JFrame();
    JPanel telaInicial = new JPanel();
    JButton botaoRegistrar = new JButton("REGISTRAR");
    JButton botaoConsltar = new JButton("CONSULTAR");
    JButton botaoVoltar = new JButton("VOLTAR");

telaInicial.setLayout(new GridLayout(3, 1, 10, 10));
botaoRegistrar.setPreferredSize(new Dimension(300, 100));
botaoConsltar.setPreferredSize(new Dimension(300, 100));

botaoRegistrar.setBackground(Color.GREEN);
botaoRegistrar.setForeground(Color.BLACK);

telaInicial.add(botaoRegistrar);

botaoConsltar.setBackground(Color.RED);
botaoConsltar.setForeground(Color.BLACK);

telaInicial.add(botaoConsltar);

botaoVoltar.setForeground(Color.BLACK);
botaoVoltar.setBackground(Color.MAGENTA);

telaInicial.add(botaoVoltar);

janelaEscolha.add(telaInicial);

janelaEscolha.setSize(400, 600);
janelaEscolha.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
janelaEscolha.setLocationRelativeTo(null);

janelaEscolha.setVisible(true);

        botaoRegistrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                TelaRegistro telaReg = new TelaRegistro();
                telaReg.telaRegistro();
                janelaEscolha.dispose();
            }
        });

                botaoConsltar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                TelaRegistrados telaRegstod = new TelaRegistrados();
                telaRegstod.telaRegistrados();
                janelaEscolha.dispose();
            }
        });

        botaoVoltar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent arg0) {
                TelaReino telaReinoVolta = new TelaReino();
                telaReinoVolta.telaReino();
                janelaEscolha.dispose();
            }
            
        });
    }

}