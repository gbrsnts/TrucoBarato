package model.DAO;

import java.util.Collection;
import model.entity.RegistroJogador;
import model.entity.RegistroPartida;

/**
 * Implementação de PartidaRepositório que salva os históricos de partida no banco de dados.
 * 
 * Implementa todas as operações específicas em PartidaRepositório.
 * 
 * @author gbrsnts
 */
public class PartidaRepositorioJpa extends RepositorioJpa<RegistroPartida>
        implements PartidaRepositorio {
    
    public PartidaRepositorioJpa(){
        super(RegistroPartida.class);
    }

    // CREATE - Registra o resultado de uma partida.
    @Override
    public void adicionar(RegistroJogador perfil, Integer pontosJogador, Integer pontosMaquina, Boolean venceu) {
        RegistroPartida registro = new RegistroPartida.Builder()
            .jogador(perfil)
            .pontosJogador(pontosJogador)
            .pontosMaquina(pontosMaquina)
            .venceu(venceu)
            .build();
        
        salvar(registro);
    }

    // READ - Retorna todas as partidas registradas.
    @Override
    public Collection<RegistroPartida> listarHistorico(){
        return listarTodos();
    }

    // DELETE - Remove todas as partidas de um jogador.
    @Override
    public boolean deletarById(Integer jogadorId){
        int removidas = emTransacao(em ->
                em.createQuery("DELETE FROM RegistroPartida p WHERE p.jogador.id = :id")
                  .setParameter("id", jogadorId)
                  .executeUpdate());
        return removidas > 0;
    }
}
