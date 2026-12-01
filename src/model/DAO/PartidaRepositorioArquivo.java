package model.DAO;

import model.entity.RegistroPartida;
import model.entity.RegistroJogador;
import java.util.Collection;
import java.util.Objects;

/**
 * Implementação do PartidaRepositorio que salva o histórico em arquivo.
 * 
 * O CRUD genérico vem de RepositorioArquivo.
 * Implementa as operações específicas de perfil declaradas em 
 * PartidaRepositorio.
 * 
 * @author gbrsnts
 */

public class PartidaRepositorioArquivo extends RepositorioArquivo<RegistroPartida>
        implements PartidaRepositorio {
   
    public PartidaRepositorioArquivo(){
        super("registros/historico.dat");
    }
    
    // CREATE - Adiciona um novo registro de partida no histórico.
    @Override
    public void adicionar(RegistroJogador perfil, Integer pontosJogador,
                          Integer pontosMaquina, Boolean venceu){
        // Criar o registro com o builder
        RegistroPartida registro = new RegistroPartida.Builder()
                .jogador(perfil)
                .pontosJogador(pontosJogador)
                .pontosMaquina(pontosMaquina)
                .venceu(venceu)
                .build();
        
        // Salva o registro
        salvar(registro);
    }
    
    // READ - Retorna todos os registros de partidas já armazenados.
    @Override
    public Collection<RegistroPartida> listarHistorico(){
        return listarTodos();
    }

    // DELETE - Remove todas as partidas associadas a um jogador específico.
    @Override
    public boolean deletarById(Integer jogadorId) {
        return removerSe(p -> Objects.equals(p.getJogadorId(), jogadorId)) > 0;
    }
}