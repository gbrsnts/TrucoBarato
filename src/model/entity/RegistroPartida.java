package model.entity;

import java.io.Serializable;
import java.time.LocalDateTime;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/**
 * Classe responsável por representar o registro de uma partida.
 * Cada objeto dessa classe armazena informações referentes a partida.
 * 
 * @author gbrsnts
 */
@Entity
@Table(name = "tb_partida")
public class RegistroPartida implements Identificavel<Integer>, Serializable {
    
    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @ManyToOne(optional = false)
    @JoinColumn(name = "jogador_id", nullable = false)
    private RegistroJogador jogador;
    
    @Column(name = "pontos_jogador", nullable = false)
    private Integer pontosJogador;
    
    @Column(name = "pontos_maquina", nullable = false)
    private Integer pontosMaquina;
    
    @Column(name = "venceu", nullable = false)
    private Boolean venceu;    
    
    @Column(name = "jogada_em", nullable = false)
    private LocalDateTime playedAt;
    
    protected RegistroPartida(){
    }    
    
    private RegistroPartida(Builder builder){
        this.jogador = builder.jogador;
        this.pontosJogador = builder.pontosJogador;
        this.pontosMaquina = builder.pontosMaquina;
        this.venceu = builder.venceu;
        this.playedAt = LocalDateTime.now();
    }
    
    // PADRÃO BUILDER
    // É uma classe aninhada estática
    
    public static class Builder{
        private RegistroJogador jogador;
        private Integer pontosJogador;
        private Integer pontosMaquina;
        private Boolean venceu;
    
        public Builder jogador(RegistroJogador jogador){
            this.jogador = jogador;
            return this;
        }

        public Builder pontosJogador(Integer pontosJogador){
            this.pontosJogador = pontosJogador;
            return this;
        }

        public Builder pontosMaquina(Integer pontosMaquina){
            this.pontosMaquina = pontosMaquina;
            return this;
        }

        public Builder venceu(Boolean venceu){
            this.venceu = venceu;
            return this;
        }
        
    
        // Valida os dados e cria o registro da partida
        public RegistroPartida build(){
            if (jogador == null || pontosJogador == null
                    || pontosMaquina == null || venceu == null) {
                throw new IllegalStateException(
                            "Registro de partida incompleto.");
                }
            return new RegistroPartida(this);
        }
    }
    
    // Retornar o ID da partida
    @Override
    public Integer getId(){
        return id;
    }
    
    // Define o ID da partida
    @Override
    public void setId(Integer id){
        this.id = id;
    }
    
    // Retorna o jogador da partida
    public RegistroJogador getJogador(){
        return jogador;
    }
    
    // Atalho para o ID do jogador da partida
    public Integer getJogadorId(){
        return jogador.getId();
    }    
    
    // Retorna os pontos do jogador.
    public Integer getPontosJogador(){
        return pontosJogador;
    }

    // Retorna os pontos da máquina.
    public Integer getPontosMaquina(){
        return pontosMaquina;
    }

    // Retorna status da partida.
    public Boolean getVenceu(){
        return venceu;
    }
    
    // Retorna data e hora em que a partida foi realizada.
    public LocalDateTime getPlayedAt(){
        return playedAt;
    }
    
    // Caso as partidas tenham o mesmo ID são consideradas iguais.
    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if (!(o instanceof RegistroPartida outra)) return false;
        return id != null && id.equals(outra.id);
    }
    
    // Valor de hashCode é fixo por classe
    @Override
    public int hashCode(){
        return getClass().hashCode();
    }
    
    /* Retorna o ID, placar e data/hora da partida.
     Utilizando quando for listar o histórico de partida. */
    @Override
    public String toString(){
        return "[" + id + "] JogadorID=" + jogador.getId() +
            " Placar=" + pontosJogador + " x " + pontosMaquina +
            " Data=" + playedAt;
    }
}
