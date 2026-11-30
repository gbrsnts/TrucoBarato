package model.jogador;

/**
 * Fábrica concreta que cria o jogador máquina a partir de um perfil.
 * 
 * @author gbrsnts
 */
public class MaquinaFactory extends JogadorFactory<JogadorMaquina> {
    private static final String NOME_MAQUINA = "Stuart";
    
    @Override
    public JogadorMaquina criarJogador() {
        return new JogadorMaquina(NOME_MAQUINA);
    }
}