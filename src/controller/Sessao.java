package controller;

import java.util.Objects;
import java.util.Optional;

/**
 * Responsável por guardar o estado da sessão de jogo.
 * 
 * @author gbrsnts
 */
public class Sessao {
    
    // Padrão Singleton (Criacional)
    // A instância da classe sessão é única.
    private static Sessao instancia;
    private Integer perfilSelecionadoId;
    
    // Construtor privado para que somente a classe possa instanciar uma sessão.
    private Sessao(){   
    }
    
    public static Sessao getInstancia(){
        if (instancia == null) {
            instancia = new Sessao();
        }
        return instancia;
    }
    
    // Seleciona um perfil.
    public void selecionar(Integer id){
        this.perfilSelecionadoId = id;
    }
    
    
    // Limpar seleção de perfil.
    public void limpar(){
        this.perfilSelecionadoId = null;
    }
    
    
    // Retorna o ID do perfil selecionado.
    public Optional<Integer> getPerfilSelecionadoId(){
        return Optional.ofNullable(perfilSelecionadoId);
    }
    
    // Valida se o ID do perfil já está selecionado.
    public boolean isSelecionado(Integer id){
        return Objects.equals(id, perfilSelecionadoId);
    }
    
    
}
