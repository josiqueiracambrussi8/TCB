package view;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

import controller.RegistroController;

public class TelaRegistro {
    public TelaRegistro() {
        
    }

    public void telaRegistro() {

        JButton btnRegistrar = new JButton("REGISTRAR");

        SpinnerNumberModel numero0 =  new SpinnerNumberModel(0, 0, null, 1);

        TelaReino associaBoolAnim = new TelaReino();
        boolean animal = associaBoolAnim.getBool();

        JFrame janelaRegistro = new JFrame();
        JPanel telaRegistro = new JPanel();

        JButton botaoVolta = new JButton("VOLTAR");

        botaoVolta.setForeground(Color.BLACK);
        botaoVolta.setBackground(Color.MAGENTA);

        janelaRegistro.setSize(400, 600);
        janelaRegistro.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janelaRegistro.setLocationRelativeTo(null);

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

        JTextField nomeCientifico = new JTextField();
        JTextField nomePopular = new JTextField();
        JTextField filo = new JTextField();
        JTextField classe = new JTextField();
        JTextField habitat = new JTextField();
        JTextField ondeVisto = new JTextField();
        JSpinner quantidadeVista = new JSpinner(numero0);
        JTextArea caracteristicas = new JTextArea();
        caracteristicas.setLineWrap(true);
        JTextField peridodoReproducao = new JTextField();
        JTextField statusNatividade = new JTextField();

        //ANIMAL
        JLabel habitoJLabel = new JLabel("Habito: ");
        JLabel dietaJLabel = new JLabel("Dieta: ");
        JLabel periodoGestacaoJLabel = new JLabel("Período De Gestação: ");
        JLabel comportamentoSocialJLabel = new JLabel("Comportamento Social: ");
        JLabel migracaoJLabel = new JLabel("Migração: ");
        JLabel extensaoTerritorialJLabel = new JLabel("Extensão Do Territorio: ");

        //COR
        habitoJLabel.setOpaque(true);
        habitoJLabel.setBackground(Color.RED);
        habitoJLabel.setForeground(Color.BLACK);

        dietaJLabel.setOpaque(true);
        dietaJLabel.setBackground(Color.RED);
        dietaJLabel.setForeground(Color.BLACK);

        periodoGestacaoJLabel.setOpaque(true);
        periodoGestacaoJLabel.setBackground(Color.RED);
        periodoGestacaoJLabel.setForeground(Color.BLACK);

        comportamentoSocialJLabel.setOpaque(true);
        comportamentoSocialJLabel.setBackground(Color.RED);
        comportamentoSocialJLabel.setForeground(Color.BLACK);

        migracaoJLabel.setOpaque(true);
        migracaoJLabel.setBackground(Color.RED);
        migracaoJLabel.setForeground(Color.BLACK);

        extensaoTerritorialJLabel.setOpaque(true);
        extensaoTerritorialJLabel.setBackground(Color.RED);
        extensaoTerritorialJLabel.setForeground(Color.BLACK);
        //FIM COR

        JTextField habito = new JTextField();
        JTextField dieta = new JTextField();
        JTextField periodoGestacao = new JTextField();
        JTextArea comportamentoSocial = new JTextArea();
        JTextArea migracao = new JTextArea();
        JTextField extensaoTerritorial = new JTextField();

        //PLANTA
        JLabel grupoEvolutivoJLabel = new JLabel("Grupo Evolutivo: ");
        JLabel tipoDeSoloJLabel = new JLabel("Tipo De Solo: ");
        JLabel necessidadeLuzJLabel = new JLabel("Necessidade De Luz: ");
        JLabel necessidadeAguaJLabel = new JLabel("Necessidade De Água: ");
        JLabel estrategiaNutricionalJLabel = new JLabel("Estratégia De Nutrição: ");

        //COR
        grupoEvolutivoJLabel.setOpaque(true);
        grupoEvolutivoJLabel.setBackground(Color.GREEN);
        grupoEvolutivoJLabel.setForeground(Color.BLACK);

        tipoDeSoloJLabel.setOpaque(true);
        tipoDeSoloJLabel.setBackground(Color.GREEN);
        tipoDeSoloJLabel.setForeground(Color.BLACK);

        necessidadeLuzJLabel.setOpaque(true);
        necessidadeLuzJLabel.setBackground(Color.GREEN);
        necessidadeLuzJLabel.setForeground(Color.BLACK);

        necessidadeAguaJLabel.setOpaque(true);
        necessidadeAguaJLabel.setBackground(Color.GREEN);
        necessidadeAguaJLabel.setForeground(Color.BLACK);

        estrategiaNutricionalJLabel.setOpaque(true);
        estrategiaNutricionalJLabel.setBackground(Color.GREEN);
        estrategiaNutricionalJLabel.setForeground(Color.BLACK);
        //FIM COR

        JTextField grupoEvolutivo = new JTextField();
        JTextField tipoDeSolo = new JTextField();
        JTextField necessidadeLuz = new JTextField();
        JTextField necessidadeAgua = new JTextField();
        JTextField estrategiaNutricional = new JTextField();

        telaRegistro.setLayout(new GridLayout(0, 2, 10, 5));

        telaRegistro.add(nomeCientificoJLabel);
        telaRegistro.add(nomeCientifico);
        telaRegistro.add(nomePopularJLabel);
        telaRegistro.add(nomePopular);
        telaRegistro.add(filoJLabel);
        telaRegistro.add(filo);
        telaRegistro.add(classeJLabel);
        telaRegistro.add(classe);
        telaRegistro.add(habitatJLabel);
        telaRegistro.add(habitat);
        telaRegistro.add(ondeVistoJLabel);
        telaRegistro.add(ondeVisto);
        telaRegistro.add(quantidadeVistaJLabel);
        telaRegistro.add(quantidadeVista);
        telaRegistro.add(caracteristicasJLabel);
        telaRegistro.add(new JScrollPane(caracteristicas));
        telaRegistro.add(periodoReproducaoJLabel);
        telaRegistro.add(peridodoReproducao);
        telaRegistro.add(satatudNatividadeJLabel);
        telaRegistro.add(statusNatividade);

        if (animal == true) {
            telaRegistro.add(habitoJLabel);
            telaRegistro.add(habito);
            telaRegistro.add(dietaJLabel);
            telaRegistro.add(dieta);
            telaRegistro.add(periodoGestacaoJLabel);
            telaRegistro.add(periodoGestacao);
            telaRegistro.add(comportamentoSocialJLabel);
            telaRegistro.add(new JScrollPane(comportamentoSocial));
            telaRegistro.add(migracaoJLabel);
            telaRegistro.add(new JScrollPane(migracao));
            telaRegistro.add(extensaoTerritorialJLabel);
            telaRegistro.add(extensaoTerritorial);
        }else {
            telaRegistro.add(grupoEvolutivoJLabel);
            telaRegistro.add(grupoEvolutivo);
            telaRegistro.add(tipoDeSoloJLabel);
            telaRegistro.add(tipoDeSolo);
            telaRegistro.add(necessidadeLuzJLabel);
            telaRegistro.add(necessidadeLuz);
            telaRegistro.add(necessidadeAguaJLabel);
            telaRegistro.add(necessidadeAgua);
            telaRegistro.add(estrategiaNutricionalJLabel);
            telaRegistro.add(estrategiaNutricional);
        }

                //BOTÃO REGISTRAR
        btnRegistrar.setBackground(Color.YELLOW);
        btnRegistrar.setForeground(Color.BLACK);
        btnRegistrar.addActionListener(new ActionListener() {
            @Override 
            public void actionPerformed(ActionEvent e){
                RegistroController controller = new RegistroController();

                String nomeCientStrng = nomeCientifico.getText();
                String nomePopulStrng = nomePopular.getText();
                String filoStrng = filo.getText();
                String calsseStrng = classe.getText();
                String habitatStrng = habitat.getText();
                String ondeVistoStrng = ondeVisto.getText();
                int quantoVistoStrng = (Integer) quantidadeVista.getValue();
                String caractestcaStrng = caracteristicas.getText();
                String periodoReprStrng = peridodoReproducao.getText();
                String statusNativistrng = statusNatividade.getText();

                if(animal == true){
                    String habitoStrng = habito.getText();
                    String dietaStrng = dieta.getText();
                    String periodoGestStrng = periodoGestacao.getText();
                    String comportSociStrng = comportamentoSocial.getText();
                    String migraSStrng = migracao.getText();
                    String extencaoTerr = extensaoTerritorial.getText();

                            //ASSOCIAÇÃO CONTROLLER ANIMAL
                    controller.cadastrarAnimal(nomeCientStrng, nomePopulStrng, filoStrng, calsseStrng, habitatStrng,
                         ondeVistoStrng, quantoVistoStrng, caractestcaStrng, periodoReprStrng, statusNativistrng,
                        habitatStrng, dietaStrng, periodoGestStrng, comportSociStrng, migraSStrng, extencaoTerr);
                } else{
                    String grupoEvoStrng = grupoEvolutivo.getText();
                    String tipoSoloStrng = tipoDeSolo.getText();
                    String necessidadeLuxStrng = necessidadeLuz.getText();
                    String necessidadeAguaStrng = necessidadeAgua.getText();
                    String estategiaNutriStrng = estrategiaNutricional.getText();
                            //ASSOCIAÇÃO CONTROLLER PLANTA
                    controller.cadastrarPlanta(nomeCientStrng, nomePopulStrng, filoStrng, calsseStrng, habitatStrng,
                         ondeVistoStrng, quantoVistoStrng, caractestcaStrng, periodoReprStrng, statusNativistrng,
                        grupoEvoStrng, tipoSoloStrng, necessidadeLuxStrng, necessidadeAguaStrng, estategiaNutriStrng);
                }

            }
        }); 

        botaoVolta.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                TelaEscolha telaEscolhaVoltar = new TelaEscolha();
                telaEscolhaVoltar.telaEscolha();
            }
            
        });

        telaRegistro.add(botaoVolta);
        telaRegistro.add(btnRegistrar);

        janelaRegistro.add(telaRegistro);

        janelaRegistro.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janelaRegistro.setLocationRelativeTo(null);

        janelaRegistro.setVisible(true);

    }
}