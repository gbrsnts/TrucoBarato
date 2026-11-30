package model.jogador;

import model.entity.RegistroJogador;

/**
 * Fábrica concreta que cria o jogador humano a partir de um perfil.
 * 
 * @author gbrsnts
 */
public class HumanoFactory extends JogadorFactory<JogadorHumano> {
    private final RegistroJogador perfil;
    
    public HumanoFactory(RegistroJogador perfil) {
        this.perfil = perfil;
    }
    
    @Override
    public JogadorHumano criarJogador() {
        return new JogadorHumano(perfil);
    }
}
