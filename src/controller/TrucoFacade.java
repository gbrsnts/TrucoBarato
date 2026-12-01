package controller;

import model.DAO.JpaUtil;
import model.DAO.JogadorRepositorio;
import model.DAO.PartidaRepositorio;
import model.DAO.JogadorRepositorioJpa;
import model.DAO.PartidaRepositorioJpa;
import model.entity.RegistroJogador;
import model.entity.RegistroPartida;
import java.util.Optional;
import dto.HistoricoDTO;
import dto.PerfilDTO;
import java.util.List;
import java.util.stream.Collectors;

/**
 * PADRÃO FACADE (Estrutural)
 * 
 * A classe atua como entrada de todo sistema para a view.
 * 
 * A view só conhece esta classe e DTOs.
 * 
 * @author gbrsnts
 */
public class TrucoFacade {
    // RELACIONAMENTO: AGREGAÇÃO
    // O controller apenas utiliza os DAOs, sem controler seu ciclo de vida.
    private PartidaRepositorio partidaRepositorio;
    private JogadorRepositorio jogadorRepositorio;
    private JogoController jogoController;
    private Sessao sessao;
    
   public TrucoFacade() {
       partidaRepositorio = new PartidaRepositorioJpa();
       jogadorRepositorio = new JogadorRepositorioJpa();
       jogoController = new JogoController(partidaRepositorio);
       sessao = Sessao.getInstancia();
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
    
    // Retorna todo o histórica das partidas armazendas, convertido em DTO.
    public List<HistoricoDTO> listarHistorico(){
        return partidaRepositorio.listarHistorico().stream()
                .map(this::paraHistoricoDTO)
                .collect(Collectors.toList());
    }
    
    // ===================================================
    // Operações relacionados ao Jogador.
    // ===================================================
    
    // Cria um novo perfil e seleciona.
    public void criarPerfil(String nome) {
        RegistroJogador registro = jogadorRepositorio.criarRegistro(nome);
        sessao.selecionar(registro.getId());
    }
    
    // Retorna todos perfis de jogadores cadastrados, convertido em DTO.
    public List<PerfilDTO> listarPerfis(){
        return jogadorRepositorio.listarPerfis().stream()
                .map(this::paraPerfilDTO)
                .collect(Collectors.toList());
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
    
    // Busca um jogador pelo seu ID como DTO.
    public Optional<PerfilDTO> buscarJogadorId(Integer id){
        return jogadorRepositorio.buscarPerfil(id).map(this::paraPerfilDTO);
    }
    
    // Conversão de entidade RegistroJogador para PerfilDTO.
    private PerfilDTO paraPerfilDTO(RegistroJogador jogador){
        return new PerfilDTO(jogador.getId(), jogador.getName());
    }
    
    
    // Conversão de RegistroPartida para HistoricoDTO.
    private HistoricoDTO paraHistoricoDTO(RegistroPartida partida){
        String nome = jogadorRepositorio.buscarPerfil(partida.getJogadorId())
                .map(RegistroJogador::getName)
                .orElse("(perfil removido)");
        
        return new HistoricoDTO(nome,
                partida.getPontosJogador(),
                partida.getPontosMaquina(),
                partida.getVenceu(),
                partida.getPlayedAt());
    }
    
    public void encerrar(){
        JpaUtil.getInstancia().fechar();
    }
}
