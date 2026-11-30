package dto;

/**
 * DTO de perfil de jogador.
 * 
 * Encaminha para a view os dados que precisam ser exibidos.
 * 
 * @author gbrsnts
 */
public class PerfilDTO {
    private final Integer id;
    private final String nome;
    
    public PerfilDTO(Integer id, String nome){
        this.id = id;
        this.nome = nome;
    }
    
    public Integer getId(){
        return id;
    }
    
    public String getNome(){
        return nome;
    }

    @Override
    public String toString() {
        return "[" + id + "]" + nome;
    }
    
    
    
    
}
