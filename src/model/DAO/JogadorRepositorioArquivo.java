package model.DAO;

import model.entity.RegistroJogador;
import java.util.Collection;
import java.util.Optional;

/**
 *  Implementação do JogadorRepositorio que salva os perfis em arquivo.
 * 
 * O CRUD genérico (salvar, buscarPorId, listarTodos, removerPorId)
 * Implementa as operações específicas de perfil declaradas em 
 * JogadorRepositorio.
 * 
 * @author gbrsnts
 */

public class JogadorRepositorioArquivo extends RepositorioArquivo<RegistroJogador>
        implements JogadorRepositorio {
    
    public JogadorRepositorioArquivo(){
        super("registros/jogador.dat");
    }
    
    // CREATE - Cria e salva um perfil de jogador.
    @Override
    public RegistroJogador criarRegistro(String nome){
        return salvar(new RegistroJogador(nome));
    }
    
    // READ - Retorna todos os perfis de jogadores já cadastrados.
    @Override
    public Collection<RegistroJogador> listarPerfis(){
        return listarTodos();
    }

    // READ - Busca um perfil pelo ID.
    @Override
    public Optional<RegistroJogador> buscarPerfil(Integer id){
        return buscarPorId(id);
    }
    
    // UPDATE - Atualiza o nome do jogador
    @Override
    public boolean atualizarNome(Integer id, String novoNome){
        
        // Busca o jogador no HashMap pelo ID
        Optional<RegistroJogador> jogador = buscarPorId(id);
        
        // Verifica se o jogador existe antes de atualizar
        if (jogador.isEmpty()){
            return false;
        }
        
        // Atualiza o atributo de nome do registro
        jogador.get().setName(novoNome);
        
        // Salva a alteração no arquivo.
        salvar(jogador.get());        
        return true;
    }

    // DELETE - Remove um perfil do sistema.
    @Override
    public boolean deletarPerfil(Integer id) {
        return removerPorId(id);
    }
}