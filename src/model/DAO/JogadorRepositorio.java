package model.DAO;

import java.util.Collection;
import java.util.Optional;
import model.entity.RegistroJogador;

/**
 * Repositório de perfis de jogador.
 * 
 * Herda o CRUD de repositório e acrescenta as operações específicas
 * de perfil.
 * @author gbrsnts
 */
public interface JogadorRepositorio extends Repositorio<RegistroJogador,
        Integer> {
    
    // CREATE - Cria e salva um perfil de jogador.
    RegistroJogador criarRegistro(String nome);
    
    // READ - Retorna todos os perfis cadastrados.
    Collection<RegistroJogador> listarPerfis();
    
    // READ - Busca um perfil pelo ID.
    Optional<RegistroJogador> buscarPerfil(Integer id);
    
    // UPDATE - Atualiza o nome do jogador.
    boolean atualizarNome(Integer id, String novoNome);
    
    // DELETE - Remove um perfil.
    boolean deletarPerfil(Integer id);
}
