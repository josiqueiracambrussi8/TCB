package view;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;

import controller.EditController;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import jdbc.ConsultaDAO;
import model.Animal;
import model.Especime;
import model.Planta;


public class TelaEdita {
    public TelaEdita() {

    }

    public void telaEdicao(int idAtual){
        SpinnerNumberModel numero0 =  new SpinnerNumberModel(0, 0, null, 1);

        TelaReino associaBoolAnim = new TelaReino();
        boolean animal = associaBoolAnim.getBool();

        Animal animalC = new Animal();
        Planta plantaC = new Planta();
        Especime especime = new Especime();

        JButton botaoRegistrar = new JButton("REGISTRAR");
        botaoRegistrar.setForeground(Color.BLACK);
        botaoRegistrar.setBackground(Color.YELLOW);

        JButton botaoVoltar = new JButton("VOLTAR");

        botaoVoltar.setForeground(Color.BLACK);
        botaoVoltar.setBackground(Color.MAGENTA);

        ConsultaDAO cnsltDAO = new ConsultaDAO();
        cnsltDAO.consulta(idAtual, animalC, plantaC);

        if(animal == true){
            especime = animalC;
        }else{
            especime = plantaC;
        }

        JFrame janelaEdita = new JFrame();
        JPanel telaEdita = new JPanel();

        janelaEdita.setSize(400, 600);
        janelaEdita.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janelaEdita.setLocationRelativeTo(null);

        telaEdita.setLayout(new GridLayout(0, 2, 10, 5));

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

            JTextArea nomeCient = new JTextArea(especime.getNomeCientifico());
            JTextArea nomePopu = new JTextArea(especime.getNomePopular());
            JTextArea filo = new JTextArea(especime.getFilo());
            JTextArea classe = new JTextArea(especime.getClasse());
            JTextArea habitat = new JTextArea(especime.getHabitat());
            JTextArea ondeVist = new JTextArea(especime.getOndeFoiVisto());
            JSpinner quantVis = new JSpinner(numero0);
            JTextArea caracter = new JTextArea(especime.getCaracteristica());
            JTextArea periRepro = new JTextArea(especime.getPeriodoReproducao());
            JTextArea statNat = new JTextArea(especime.getStatusDeNatividade());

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

            //ANIMAL POR ANIMAL
            JTextArea habito = new JTextArea(animalC.getHabito());
            JTextArea dieta = new JTextArea(animalC.getDieta());
            JTextArea comprtSoci = new JTextArea(animalC.getComportamentoSocial());
            JTextArea periGest = new JTextArea(animalC.getPeriodoGestacao());
            JTextArea migra = new JTextArea(animalC.getMigracao());
            JTextField extnTerr = new JTextField(animalC.getExtencaoTerritorial());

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

            //PLANTA POR PRANTA
            JTextArea grupEvo = new JTextArea(plantaC.getGrupoEvolutivo());
            JTextArea tipSo = new JTextArea(plantaC.getTipoDeSolo());
            JTextArea necessLux = new JTextArea(plantaC.getNecessidadeDeLuz());
            JTextArea necessWater = new JTextArea(plantaC.getNecessidadeDeAgua());
            JTextArea esatratNutr = new JTextArea(plantaC.getEstrategiaNutricional());

        telaEdita.add(nomeCientificoJLabel);
        telaEdita.add(nomeCient);
        telaEdita.add(nomePopularJLabel);
        telaEdita.add(nomePopu);
        telaEdita.add(filoJLabel);
        telaEdita.add(filo);
        telaEdita.add(classeJLabel);
        telaEdita.add(classe);
        telaEdita.add(habitatJLabel);
        telaEdita.add(habitat);
        telaEdita.add(ondeVistoJLabel);
        telaEdita.add(ondeVist);
        telaEdita.add(quantidadeVistaJLabel);
        telaEdita.add(quantVis);
        telaEdita.add(caracteristicasJLabel);
        telaEdita.add(caracter);
        telaEdita.add(periodoReproducaoJLabel);
        telaEdita.add(periRepro);
        telaEdita.add(satatudNatividadeJLabel);
        telaEdita.add(statNat);

        if ( animal == true) {
            telaEdita.add(habitoJLabel);
            telaEdita.add(habito);
            telaEdita.add(dietaJLabel);
            telaEdita.add(dieta);
            telaEdita.add(comportamentoSocialJLabel);
            telaEdita.add(comprtSoci);
            telaEdita.add(periodoGestacaoJLabel);
            telaEdita.add(periGest);
            telaEdita.add(migracaoJLabel);
            telaEdita.add(migra);
            telaEdita.add(extensaoTerritorialJLabel);
            telaEdita.add(extnTerr);

        }else{
            telaEdita.add(grupoEvolutivoJLabel);
            telaEdita.add(grupEvo);
            telaEdita.add(tipoDeSoloJLabel);
            telaEdita.add(tipSo);
            telaEdita.add(necessidadeLuzJLabel);
            telaEdita.add(necessLux);
            telaEdita.add(necessidadeAguaJLabel);
            telaEdita.add(necessWater);
            telaEdita.add(estrategiaNutricionalJLabel);
            telaEdita.add(esatratNutr);

        }

        telaEdita.add(botaoRegistrar);

        botaoRegistrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                EditController controller = new EditController();

                String nomeCientStrng = nomeCient.getText();
                String nomePopulStrng = nomePopu.getText();
                String filoStrng = filo.getText();
                String calsseStrng = classe.getText();
                String habitatStrng = habitat.getText();
                String ondeVistoStrng = ondeVist.getText();
                int quantoVistoStrng = (Integer) quantVis.getValue();
                String caractestcaStrng = caracter.getText();
                String periodoReprStrng = periRepro.getText();
                String statusNativistrng = statNat.getText();

                if(animal == true){
                    String habitoStrng = habito.getText();
                    String dietaStrng = dieta.getText();
                    String periodoGestStrng = periGest.getText();
                    String comportSociStrng = comprtSoci.getText();
                    String migraSStrng = migra.getText();
                    String extencaoTerr = extnTerr.getText();

                            //ASSOCIAÇÃO CONTROLLER ANIMAL
                    controller.editaAnimal(idAtual,nomeCientStrng, nomePopulStrng, filoStrng, calsseStrng, habitatStrng,
                         ondeVistoStrng, quantoVistoStrng, caractestcaStrng, periodoReprStrng, statusNativistrng,
                        habitoStrng, dietaStrng, periodoGestStrng, comportSociStrng, migraSStrng, extencaoTerr);
                } else{
                    String grupoEvoStrng = grupEvo.getText();
                    String tipoSoloStrng = tipSo.getText();
                    String necessidadeLuxStrng = necessLux.getText();
                    String necessidadeAguaStrng = necessWater.getText();
                    String estategiaNutriStrng = esatratNutr.getText();
                            //ASSOCIAÇÃO CONTROLLER PLANTA
                    controller.editaPlanta(idAtual, nomeCientStrng, nomePopulStrng, filoStrng, calsseStrng, habitatStrng,
                         ondeVistoStrng, quantoVistoStrng, caractestcaStrng, periodoReprStrng, statusNativistrng,
                          grupoEvoStrng, tipoSoloStrng, necessidadeLuxStrng, necessidadeAguaStrng, estategiaNutriStrng);
                }

            }  
        });

        botaoVoltar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                TelaConsulta telaConsultaVoltar = new TelaConsulta();
                telaConsultaVoltar.telaConsulta(idAtual);
                janelaEdita.dispose();
            }
            
        });

           telaEdita.add(botaoVoltar);

        janelaEdita.add(telaEdita);
        janelaEdita.setVisible(true);

    }
}
