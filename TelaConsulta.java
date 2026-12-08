package view;

import javax.swing.*;

import jdbc.ConsultaDAO;
import model.Animal;
import model.Especime;
import model.Planta;

import java.awt.*;

public class TelaConsulta {
    public void telaDados(){
        Especime especime = null;
        Animal animalMdl = null;
        Planta plantaMdl = null;

        TelaReino associaBoolAnim = new TelaReino();
        boolean animal = associaBoolAnim.getBool();

        ConsultaDAO cnsltDAO = new ConsultaDAO();
        //TERMINAR A ASSOCIAÇÃO E FAZER O IF

        JFrame janelaConsulta = new JFrame();
        JPanel telaConsulta = new JPanel();

        janelaConsulta.setSize(400, 600);
        janelaConsulta.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janelaConsulta.setLocationRelativeTo(null);

        //ESPECIME
        JLabel nomeCientificoJLabel = new JLabel("Nome Científico: ");
        JLabel nomePopularJLabel = new JLabel("Nome Popular: ");
        JLabel filoJLabel = new JLabel("Filo: ");
        JLabel classeJLabel = new JLabel("Classe: ");
        JLabel habitatJLabel = new JLabel("Habitat: ");
        JLabel ondeVistoJLabel = new JLabel("Onde Foi Visto: ");
        JLabel quantidadeVistaJLabel = new JLabel("Quanto Foi Visto: ");
        JLabel caracteristicasJLabel = new JLabel("Características: ");
        JLabel periodoReproducaoJLabel = new JLabel("Período Reprodutivo: ");
        JLabel satatudNatividadeJLabel = new JLabel("Satatus De Natividade: ");

        //CORZIHA
        nomeCientificoJLabel.setOpaque(true);
        nomeCientificoJLabel.setBackground(Color.CYAN);
        nomeCientificoJLabel.setForeground(Color.BLACK);

        nomePopularJLabel.setOpaque(true);
        nomePopularJLabel.setBackground(Color.CYAN);
        nomePopularJLabel.setForeground(Color.BLACK);

        filoJLabel.setOpaque(true);
        filoJLabel.setBackground(Color.CYAN);
        filoJLabel.setForeground(Color.BLACK);

        classeJLabel.setOpaque(true);
        classeJLabel.setBackground(Color.CYAN);
        classeJLabel.setForeground(Color.BLACK);

        habitatJLabel.setOpaque(true);
        habitatJLabel.setBackground(Color.CYAN);
        habitatJLabel.setForeground(Color.BLACK);

        ondeVistoJLabel.setOpaque(true);
        ondeVistoJLabel.setBackground(Color.CYAN);
        ondeVistoJLabel.setForeground(Color.BLACK);

        quantidadeVistaJLabel.setOpaque(true);
        quantidadeVistaJLabel.setBackground(Color.CYAN);
        quantidadeVistaJLabel.setForeground(Color.BLACK);
        
        caracteristicasJLabel.setOpaque(true);
        caracteristicasJLabel.setBackground(Color.CYAN);
        caracteristicasJLabel.setForeground(Color.BLACK);

        periodoReproducaoJLabel.setOpaque(true);
        periodoReproducaoJLabel.setBackground(Color.CYAN);
        periodoReproducaoJLabel.setForeground(Color.BLACK);

        satatudNatividadeJLabel.setOpaque(true);
        satatudNatividadeJLabel.setBackground(Color.CYAN);
        satatudNatividadeJLabel.setForeground(Color.BLACK);
        //FIM COR

        //especime RECEBERÁ OS DADOS DOS OTO DAI COLOCAREMOS especime NAS JLABEL
        JLabel nomeCient = new JLabel();

        //QUANDO FOR SÓ DE PLANTYA OU ANIUMAL DAI É animal OU planta
    }
}
