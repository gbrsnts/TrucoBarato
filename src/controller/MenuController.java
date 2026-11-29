package controller;

import model.DAO.JogadorRepositorio;
import model.DAO.JogadorRepositorioArquivo;
import model.DAO.PartidaRepositorio;
import model.DAO.PartidaRepositorioArquivo;
import model.entity.RegistroJogador;
import model.entity.RegistroPartida;
import java.util.Collection;
import java.util.Optional;

/**
 * Classe responsável pelo controle do menu do jogo.
 * A classe atua como intermediária entre a visualização (View)
 * e as classes de lógica e persistência de dados.
 * 
 * @author gbrsnts
 */
public class MenuController {
    // RELACIONAMENTO: AGREGAÇÃO
    // O controller apenas utiliza os DAOs, sem controler seu ciclo de vida.
    private PartidaRepositorio partidaRepositorio;
    private JogadorRepositorio jogadorRepositorio;
    private JogoController jogoController;
    private Sessao sessao;
    
   public MenuController() {
       partidaRepositorio = new PartidaRepositorioArquivo();
       jogadorRepositorio = new JogadorRepositorioArquivo();
       jogoController = new JogoController(partidaRepositorio);
       sessao = new Sessao();
   }
   
   // Inicia uma nova partida utilizando o perfil selecionado. 
   // ifPresent só executa se houver perfil; jogoController::iniciarPartida é referência de método.
    public void iniciarPartida() {
        getPerfilSelecionado().ifPresent(jogoController::iniciarPartida);
    }
    
    // Busca o perfil que está com o ID na sessão.
    
    private Optional<RegistroJogador> getPerfilSelecionado(){
        return sessao.getPerfilSelecionadoId().flatMap(jogadorRepositorio::buscarPerfil);
    }
    
    // ===================================================
    // Operações relacionados ao histórico.
    // ===================================================
    
    // Retorna todo o histórica das partidas armazendas.
    public Collection<RegistroPartida> listarHistorico(){
        return partidaRepositorio.listarHistorico();
    }
    
    // ===================================================
    // Operações relacionados ao Jogador.
    // ===================================================
    
    // Cria um novo perfil e seleciona.
    public void criarPerfil(String nome) {
        RegistroJogador registro = jogadorRepositorio.criarRegistro(nome);
        sessao.selecionar(registro.getId());
    }
    
    // Retorna todos perfis de jogadores cadastrados.
    public Collection<RegistroJogador> listarPerfis(){
        return jogadorRepositorio.listarPerfis();
    }
    
    
    // Define o perfil que será utilizado nas próximas operações.
    public boolean selecionarPerfil(Integer id){
        // Só seleciona o perfil se ele existir.
        if (jogadorRepositorio.buscarPerfil(id).isEmpty()){
            return false;
        }
        sessao.selecionar(id);
        return true;
    }
    
    // Remove o perfil de jogador e as partidas associadas a ele.
    public boolean deletarPerfil(Integer id){
        partidaRepositorio.deletarById(id);
        
        // Se o perfil deletado era o selecionado, limpa seleção.
        if (sessao.isSelecionado(id)){
            sessao.limpar();
        }
        
        return jogadorRepositorio.deletarPerfil(id);
    }
    
    // Retorna o nome do perfil selecionado ou vazio se nenhum estiver selecionado.
    public Optional<String> buscarNome() {
       return getPerfilSelecionado().map(RegistroJogador::getName);
    }
    
    // Altera o nome de um jogador
    public boolean alterarNomePerfil(Integer id, String novoNome){
        return jogadorRepositorio.atualizarNome(id, novoNome);
    }
    
    // Busca um jogador pelo seu ID.
    public Optional<RegistroJogador> buscarJogadorId(Integer id){
        return jogadorRepositorio.buscarPerfil(id);
    }
}
