package model.DAO;

import java.util.Collection;
import model.entity.RegistroJogador;
import model.entity.RegistroPartida;

/**
 * Repositório do histórico de partidas.
 * 
 * @author gbrsnts
 */
public interface PartidaRepositorio extends Repositorio<RegistroPartida,
        Integer> {
    
    // CREATE - Registra o resultado de uma partida.
    void adicionar(RegistroJogador perfil, Integer pontosJogador,
            Integer pontosMaquinas, Boolean venceu);
    
    // READ - Retornar todas a s partidas registradas.
    Collection<RegistroPartida> listarHistorico();
    
    // DELETE - Remove todas as partidas de um jogador.
    boolean deletarById(Integer jogadorId);    
}
