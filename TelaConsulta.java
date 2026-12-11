package view;

import javax.swing.*;

import jdbc.ConsultaDAO;
import jdbc.Delete;
import model.Animal;
import model.Especime;
import model.Planta;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TelaConsulta {
    public TelaConsulta() {

    }

    public void telaConsulta(int idAtual){
        TelaReino associaBoolAnim = new TelaReino();
        boolean animal = associaBoolAnim.getBool();

        Animal animalC = new Animal();
        Planta plantaC = new Planta();
        Especime especime = new Especime();

        JButton botaoEdita = new JButton("EDITAR");
        botaoEdita.setForeground(Color.BLACK);
        botaoEdita.setBackground(Color.ORANGE);

        JButton botaoVolta = new JButton("VOLTAR");
        botaoVolta.setForeground(Color.BLACK);
        botaoVolta.setBackground(Color.MAGENTA);

        JButton botaoExcluir = new JButton("EXCLUIR");
        botaoExcluir.setForeground(Color.BLACK);
        botaoExcluir.setBackground(Color.YELLOW);

        ConsultaDAO cnsltDAO = new ConsultaDAO();
        cnsltDAO.consulta(idAtual, animalC, plantaC);;

        if(animal == true){
            especime = animalC;
        }else{
            especime = plantaC;
        }

        JFrame janelaConsulta = new JFrame();
        JPanel telaConsulta = new JPanel();

        janelaConsulta.setSize(400, 600);
        janelaConsulta.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janelaConsulta.setLocationRelativeTo(null);

        telaConsulta.setLayout(new GridLayout(0, 2, 10, 5));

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

        //ESPECIME DADOS DEFOULT; SEM NECESSIDADE DE "IF(animal == true)" POIS JA FOI FEITO NO COMEÇO D CÓDIGO
        //DANDO ASSIM A VARIAVEL especime OS ATRIBUTOS RESPECTIVOS.
            JLabel nomeCient = new JLabel(especime.getNomeCientifico());
            JLabel nomePopu = new JLabel(especime.getNomePopular());
            JLabel filo = new JLabel(especime.getFilo());
            JLabel classe = new JLabel(especime.getClasse());
            JLabel habitat = new JLabel(especime.getHabitat());
            JLabel ondeVist = new JLabel(especime.getOndeFoiVisto());
            JLabel quantVis = new JLabel(String.valueOf(especime.getQuantoFoiVisto()));
            JTextArea caracter = new JTextArea(especime.getCaracteristica());
            caracter.setLineWrap(true);
            caracter.setEditable(false);
            JLabel periRepro = new JLabel(especime.getPeriodoReproducao());
            JLabel statNat = new JLabel(especime.getStatusDeNatividade());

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
            JLabel habito = new JLabel(animalC.getHabito());
            JLabel dieta = new JLabel(animalC.getDieta());
            JTextArea comprtSoci = new JTextArea(animalC.getComportamentoSocial());
            comprtSoci.setLineWrap(true);
            comprtSoci.setEditable(false);
            JLabel periGest = new JLabel(animalC.getPeriodoGestacao());
            JTextArea migra = new JTextArea(animalC.getMigracao());
            migra.setLineWrap(true);
            migra.setEditable(false);
            JLabel extnTerr = new JLabel(String.valueOf(animalC.getExtencaoTerritorial()));
            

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
            JLabel grupEvo = new JLabel(plantaC.getGrupoEvolutivo());
            JLabel tipSo = new JLabel(plantaC.getTipoDeSolo());
            JLabel necessLux = new JLabel(plantaC.getNecessidadeDeLuz());
            JLabel necessWater = new JLabel(plantaC.getNecessidadeDeAgua());
            JLabel esatratNutr = new JLabel(plantaC.getEstrategiaNutricional());

        telaConsulta.add(nomeCientificoJLabel);
        telaConsulta.add(nomeCient);
        telaConsulta.add(nomePopularJLabel);
        telaConsulta.add(nomePopu);
        telaConsulta.add(filoJLabel);
        telaConsulta.add(filo);
        telaConsulta.add(classeJLabel);
        telaConsulta.add(classe);
        telaConsulta.add(habitatJLabel);
        telaConsulta.add(habitat);
        telaConsulta.add(ondeVistoJLabel);
        telaConsulta.add(ondeVist);
        telaConsulta.add(quantidadeVistaJLabel);
        telaConsulta.add(quantVis);
        telaConsulta.add(caracteristicasJLabel);
        telaConsulta.add(caracter);
        telaConsulta.add(periodoReproducaoJLabel);
        telaConsulta.add(periRepro);
        telaConsulta.add(satatudNatividadeJLabel);
        telaConsulta.add(statNat);

        if ( animal == true) {
            telaConsulta.add(habitoJLabel);
            telaConsulta.add(habito);
            telaConsulta.add(dietaJLabel);
            telaConsulta.add(dieta);
            telaConsulta.add(comportamentoSocialJLabel);
            telaConsulta.add(comprtSoci);
            telaConsulta.add(periodoGestacaoJLabel);
            telaConsulta.add(periGest);
            telaConsulta.add(migracaoJLabel);
            telaConsulta.add(migra);
            telaConsulta.add(extensaoTerritorialJLabel);
            telaConsulta.add(extnTerr);

        }else{
            telaConsulta.add(grupoEvolutivoJLabel);
            telaConsulta.add(grupEvo);
            telaConsulta.add(tipoDeSoloJLabel);
            telaConsulta.add(tipSo);
            telaConsulta.add(necessidadeLuzJLabel);
            telaConsulta.add(necessLux);
            telaConsulta.add(necessidadeAguaJLabel);
            telaConsulta.add(necessWater);
            telaConsulta.add(estrategiaNutricionalJLabel);
            telaConsulta.add(esatratNutr);

        }

        botaoEdita.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                TelaEdita telaEditar = new TelaEdita();
                telaEditar.telaEdicao(idAtual);
                janelaConsulta.dispose();
            }
        });

        botaoVolta.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                TelaRegistrados telaRegisVoltar = new TelaRegistrados();
                telaRegisVoltar.telaRegistrados();
                janelaConsulta.dispose();
            }
            
        });

        botaoExcluir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Delete delete = new Delete();
                delete.delete(idAtual);
                
            }
            
        });

        telaConsulta.add(botaoEdita);
             telaConsulta.add(botaoVolta);
                telaConsulta.add(botaoExcluir);

        janelaConsulta.add(telaConsulta);

        janelaConsulta.setVisible(true);
    }
}
