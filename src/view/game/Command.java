package view.game;

/**
 * PADRÃO COMMAND (Comportamental)
 * 
 * Representa uma ação do menu do jogo.
 * 
 * O menu chama o command.
 * 
 * É a interface com um único método.
 *
 * @author gbrsnts
 */
public interface Command {
    // Executa a ação a partir do commando.
    void executar();
    
}
