package br.edu.ifpr.view;

import javax.swing.*;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TelaReino {

    static boolean animal = false;

    public static boolean getBool(){
        return animal;
    }
 public static void main(String[] args) {
    JFrame janelaReino = new JFrame();
    JPanel telaReino = new JPanel();
    JButton botaoAnimal = new JButton("ANIMAL");
    JButton botaoPlanta = new JButton("PLANTA");

    telaReino.setLayout(new GridLayout(2, 1, 10, 10));
    botaoAnimal.setPreferredSize(new Dimension(300, 100));
    botaoPlanta.setPreferredSize(new Dimension(300, 100));

    botaoAnimal.setBackground(Color.RED);
    botaoAnimal.setForeground(Color.BLACK);

    botaoPlanta.setBackground(Color.GREEN);
    botaoPlanta.setForeground(Color.BLACK);

    telaReino.add(botaoAnimal);
    telaReino.add(botaoPlanta);

    janelaReino.add(telaReino);

    janelaReino.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    janelaReino.setLocationRelativeTo(null);

    janelaReino.setVisible(true);

    botaoAnimal.addActionListener(new ActionListener() {
        @Override 
        public void actionPerformed(ActionEvent e){
            animal = true;
        }
    });

 }
    
}
