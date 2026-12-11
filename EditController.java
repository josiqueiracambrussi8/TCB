package controller;

import jdbc.AnimalDAO;
import jdbc.PlantaDAO;
import model.Animal;
import model.Especime;
import model.Planta;

public class EditController {
    public void editaAnimal(int id, String nomeCient, String nomePopu, String filox, String classex, String habitax,
        String ondeVistox, int quantoVistox, String caracteristix, String periodoReprodx, String statusNativx,
    String habitox, String dietax, String periodoGestx, String comportSocix, String migracx, String extencTerrx){
            
            Animal animal = new Animal();
            animal.setId(id);;
            animal.setNomeCientifico(nomeCient);
            animal.setNomePopular(nomePopu);
            animal.setFilo(filox);
            animal.setClasse(classex);
            animal.setHabitat(habitax);
            animal.setOndeFoiVisto(ondeVistox);
            animal.setQuantoFoiVisto(quantoVistox);
            animal.setCaracteristica(caracteristix);
            animal.setPeriodoReproducao(periodoReprodx);
            animal.setStatusDeNatividade(statusNativx);
            animal.setHabito(habitox);
            animal.setDieta(dietax);
            animal.setPeriodoGestacao(periodoGestx);
            animal.setComportamentoSocial(comportSocix);
            animal.setMigracao(migracx);
            animal.setExtencaoTerritorial(extencTerrx);

            AnimalDAO animalDAO = new AnimalDAO();
            animalDAO.update(animal);

    }

    public void editaPlanta(int id, String nomeCient, String nomePopu, String filox, String classex, String habitax,
        String ondeVistox, int quantoVistox, String caracteristix, String periodoReprodx, String statusNativx,
    String grupoEvox, String tipoSolox, String necessidadeLux, String necessidadeAgux, String estrategiaNutrix){
                   
            Planta planta = new Planta();
            planta.setId(id);
            planta.setNomeCientifico(nomeCient);
            planta.setNomePopular(nomePopu);
            planta.setFilo(filox);
            planta.setClasse(classex);
            planta.setHabitat(habitax);
            planta.setOndeFoiVisto(ondeVistox);
            planta.setQuantoFoiVisto(quantoVistox);
            planta.setCaracteristica(caracteristix);
            planta.setPeriodoReproducao(periodoReprodx);
            planta.setStatusDeNatividade(statusNativx);
            planta.setGrupoEvolutivo(grupoEvox);
            planta.setTipoDeSolo(tipoSolox);
            planta.setNecessidadeDeLuz(necessidadeLux);
            planta.setNecessidadeDeAgua(necessidadeAgux);
            planta.setEstrategiaNutricional(estrategiaNutrix);

            PlantaDAO plantaDAO = new PlantaDAO();
            plantaDAO.update(planta);
    }

}
