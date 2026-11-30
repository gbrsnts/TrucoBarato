package model.jogador;

/**
 * Classe abstrata para criar o jogador.
 * Cada jogador será criado de acordo com o método da subclasse.
 * 
 * O tipo genérico irá indicar qual o tipo de jogador será criado.
 * 
 * @author gbrsnts
 */
public abstract class JogadorFactory<T extends Jogador> {
    
    public abstract T criarJogador();
    
}
