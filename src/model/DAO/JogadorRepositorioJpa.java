package model.DAO;

import java.util.Collection;
import java.util.Optional;
import model.entity.RegistroJogador;

/**
 * Implementação de JogadorRepositório que salva os perfis no banco de dados.
 * 
 * Implementa todas as operações específicas em JOgadorRepositório.
 * 
 * @author gbrsnts
 */
public class JogadorRepositorioJpa extends RepositorioJpa<RegistroJogador>
        implements JogadorRepositorio {
    
    public JogadorRepositorioJpa(){
        super(RegistroJogador.class);
    }
    
    // CREATE - Cria e salva um perfil de jogador.
    @Override
    public RegistroJogador criarRegistro(String nome){
        return salvar(new RegistroJogador(nome));
    }
    
    // READ - Retorna todos os perfis cadastrados.
    @Override
    public Collection<RegistroJogador> listarPerfis(){
        return listarTodos();
    }
    
    // READ - Buscar um perfil pelo ID.
    @Override
    public Optional<RegistroJogador> buscarPerfil(Integer id){
        return buscarPorId(id);
    }
    
    // UPDATE - Atualiza o nome do jogador.
    @Override
    public boolean atualizarNome(Integer id, String novoNome){
        Optional<RegistroJogador> jogador = buscarPorId(id);
        
        if(jogador.isEmpty()){
            return false;
        }
        
        jogador.get().setName(novoNome);
        
        salvar(jogador.get());
        return true;
    }
    
    // DELETE - Remove um perfil.
    @Override
    public boolean deletarPerfil(Integer id){
        return removerPorId(id);
    }
    
}
