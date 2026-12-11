package jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jdbc.NomeEspCnsltDAO;
import model.Animal;
import model.Planta;
import view.TelaReino;

public class ConsultaDAO {
    public void consulta(int idAtual, Animal animal, Planta planta){
        TelaReino associaBollAni = new TelaReino();
        Boolean animalTF = associaBollAni.getBool();

            Connection conexao = null;
            PreparedStatement stmt = null;
            ResultSet rs = null;

        if(animalTF == true){
            String sqlA = "SELECT * FROM especime INNER JOIN especime_animal ON especime.id_especime = especime_animal.id_especime_An " +
            "WHERE especime.id_especime = ?";

            try {
                conexao = Conexao.getInstancia().conectar();
                stmt = conexao.prepareStatement(sqlA);
                stmt.setInt(1, idAtual);
                rs = stmt.executeQuery();

                while (rs.next()) {
                    animal.setId(rs.getInt("id_especime"));
                    animal.setNomeCientifico(rs.getString("nome_cientifico"));
                    animal.setNomePopular(rs.getString("nome_popular"));
                    animal.setFilo(rs.getString("filo"));
                    animal.setClasse(rs.getString("classe"));
                    animal.setHabitat(rs.getString("habitat"));
                    animal.setOndeFoiVisto(rs.getString("onde_visto"));
                    animal.setQuantoFoiVisto(rs.getInt("quanto_visto"));      
                    animal.setCaracteristica(rs.getString("caracteristica"));        
                    animal.setPeriodoReproducao(rs.getString("periodo_reproducao"));
                    animal.setStatusDeNatividade(rs.getString("status_natividade"));    
                    
                    animal.setHabito(rs.getString("habito"));
                    animal.setDieta(rs.getString("dieta"));
                    animal.setComportamentoSocial(rs.getString("comportamento_social"));
                    animal.setPeriodoGestacao(rs.getString("periodo_gestacao"));
                    animal.setMigracao(rs.getString("migracao"));
                    animal.setExtencaoTerritorial(rs.getString("extensao_territorio"));
                }

            } catch (Exception e) {
            e.printStackTrace();     
            }
        }else{
            String sqlP = "SELECT * FROM especime INNER JOIN especime_planta ON especime.id_especime = especime_planta.id_especime_Pl " + 
            "WHERE especime.id_especime = ?";

            try {
                conexao = Conexao.getInstancia().conectar();
                stmt = conexao.prepareStatement(sqlP);  
                stmt.setInt(1, idAtual);
                rs = stmt.executeQuery();

                while (rs.next()) {
                    planta.setId(rs.getInt("id_especime"));
                    planta.setNomeCientifico(rs.getString("nome_cientifico"));
                    planta.setNomePopular(rs.getString("nome_popular"));
                    planta.setFilo(rs.getString("filo"));
                    planta.setClasse(rs.getString("classe"));
                    planta.setHabitat(rs.getString("habitat"));
                    planta.setOndeFoiVisto(rs.getString("onde_visto"));
                    planta.setQuantoFoiVisto(rs.getInt("quanto_visto"));      
                    planta.setCaracteristica(rs.getString("caracteristica"));        
                    planta.setPeriodoReproducao(rs.getString("periodo_reproducao"));
                    planta.setStatusDeNatividade(rs.getString("status_natividade"));  
                    
                    planta.setGrupoEvolutivo(rs.getString("grupo_evolutivo"));
                    planta.setTipoDeSolo(rs.getString("tipo_solo"));
                    planta.setNecessidadeDeLuz(rs.getString("necessidade_luz"));
                    planta.setNecessidadeDeAgua(rs.getString("necessidade_agua"));
                    planta.setEstrategiaNutricional(rs.getString("estrategia_nutricional"));
                }
            } catch (Exception e) {
            e.printStackTrace();     
            }
        }
    }
}
