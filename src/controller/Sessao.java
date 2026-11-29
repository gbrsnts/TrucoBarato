package controller;

import java.util.Objects;
import java.util.Optional;

/**
 * Responsável por guardar o estado da sessão de jogo.
 * 
 * @author gbrsnts
 */
public class Sessao {
    private Integer perfilSelecionadoId;
    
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
