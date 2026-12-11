package jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;

import view.TelaReino;

public class Delete {
        public void delete(int idAtual){
        TelaReino associaBoll = new TelaReino();
        Boolean animal = associaBoll.getBool();

        String sqlTabelaFilha = null;

        if(animal == true){
        sqlTabelaFilha = "DELETE * FROM especime_animal WHERE id_especime_An = ?;";
        }else{
        sqlTabelaFilha = "DELETE * FROM especime_planta WHERE id_especime_Pl = ?;";
        }

        String tabelaPai = "DELETE * FROM especime WHERE id_especime = ?;";
     
        Connection conexao = null;
        PreparedStatement stmt = null;

        try {
            conexao = Conexao.getInstancia().conectar();
            stmt = conexao.prepareStatement(tabelaPai);

            stmt.setInt(1, idAtual);

        } catch (Exception e) {
            System.out.println("deu bom não");
            e.printStackTrace();
        }

        try {
            conexao = Conexao.getInstancia().conectar();
            stmt = conexao.prepareStatement(sqlTabelaFilha);

            stmt.setInt(1, idAtual);
        } catch (Exception e) {
            System.out.println("deu bom não");
            e.printStackTrace();
        }
        
    }
}
