package dto;

import java.time.LocalDateTime;

/**
 * DTO de historico de partida.
 * 
 * Encaminha para a view os dados que precisam ser exibidos.
 * Sem precisar buscar o jogador de cada partida.
 * 
 * @author gbrsnts
 */
public class HistoricoDTO {
    private final String nomeJogador;
    private final Integer pontosJogador;
    private final Integer pontosMaquina;
    private final Boolean venceu;
    private final LocalDateTime jogadaEm;
    
    public HistoricoDTO(String nomeJogador, Integer pontosJogador,
            Integer pontosMaquina, Boolean venceu, LocalDateTime jogadaEm){
        this.nomeJogador = nomeJogador;
        this.pontosJogador = pontosJogador;
        this.pontosMaquina = pontosMaquina;
        this.venceu = venceu;
        this.jogadaEm = jogadaEm;
    }
    
    public String getNomeJogador(){
        return nomeJogador;
    }
    
    public Integer getPontosJogador(){
        return pontosJogador;
    }
    
    public Integer getPontosMaquina(){
        return pontosMaquina;
    }
    
    public Boolean getVenceu(){
        return venceu;
    }
    
    public LocalDateTime getJogadaEm(){
        return jogadaEm;
    }
    
}
