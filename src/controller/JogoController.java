package controller;

import model.DAO.PartidaRepositorio;
import model.entity.RegistroJogador;
import model.jogador.JogadorHumano;
import model.jogador.JogadorMaquina;
import model.game.Partida;
import view.game.ViewPartida;
import model.jogador.HumanoFactory;
import model.jogador.JogadorFactory;
import model.jogador.MaquinaFactory;

/**
 * Classe responsável pelo controle e gerenciamento das partidas.
 * A classe atua como intermediária entre a interface do usuário (View)
 * e lógica do jogo (Model)
 * 
 * @author gbrsnts
 */
public class JogoController {
    // RELACIONAMENTO: AGREGAÇÃO
    // O controller apenas utiliza o DAO, sem controler seu ciclo de vida.
    // Declara objeto responsável pela persistência do histórico.
   private PartidaRepositorio partidaRepositorio;
    
    // Recebe uma instância do DAO de histórico, permitindo registrar o resultado.
    public JogoController(PartidaRepositorio partidaRepositorio){
        this.partidaRepositorio = partidaRepositorio;
    }

    // Inicia uma nova partida.
    public void iniciarPartida(RegistroJogador perfil){
        // Cria a fábrica responsável por cada tipo de jogador.
        // A fábrica do jogador recebe o perfil para associar a partida.
        JogadorFactory<JogadorHumano> fabricaHumano = new HumanoFactory(perfil);
        JogadorFactory<JogadorMaquina> fabricaMaquina = new MaquinaFactory();
        
        
        // Utiliza as fábriacas para criar os jogadores.
        JogadorHumano humano = fabricaHumano.criarJogador();
        JogadorMaquina maquina = fabricaMaquina.criarJogador();
        
        // Cria uma nova partida contendo os dois jogadores.
        Partida partida = new Partida(humano, maquina);
        
        Partida.Resultado resultado;
        
        try{
            resultado = partida.iniciarPartida();
        } catch (Partida.DesistenciaException e){
            ViewPartida.desistencia(humano);
            return;
        }
        
        partidaRepositorio.adicionar(perfil,
                resultado.getPontosHumano(),
                resultado.getPontosMaquina(),
                resultado.getHumanoVenceu());
    }
    
}