package view.game;

import dto.HistoricoDTO;
import dto.PerfilDTO;
import controller.TrucoFacade;
import java.time.format.DateTimeFormatter;
import java.util.Optional;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import view.util.Input;


/**
 * Classe do jogo responsável pela interação com o usuário.
 * Função de exibir o menu principal, interagir com o usuário
 * e e encaminhar as solicitações ao TrucoFacade.
 * 
 * @author gbrsnts 
 */
public class ViewMenu {    
    private TrucoFacade facade;
    
    // Valida se o menu continua em execução.
    private boolean executando;
    
    private final Map<Integer, OpcaoMenu> opcoes = new LinkedHashMap<>();
    
    // CLASSE ANINHADA ESTÁTICA
    private static class OpcaoMenu{
        private final String descricao;
        private final Command command;
        
        OpcaoMenu(String descricao, Command command){
            this.descricao = descricao;
            this.command  = command;
        }
    }
    
    // Inicializa a view associando ao facade do sistema.
    public ViewMenu(TrucoFacade facade){
        this.facade = facade;
        registrarOpcoes();
    }
    
    // PADRÃO COMMAND
    private void registrarOpcoes(){
        opcoes.put(1, new OpcaoMenu("Criar perfil", this::criarPerfil));
        opcoes.put(2, new OpcaoMenu("Selecionar perfil", this::selecionarPerfil));
        opcoes.put(3, new OpcaoMenu("Jogar", this::iniciarPartida));
        opcoes.put(4, new OpcaoMenu("Historico", this::exibirHistorico));
        opcoes.put(5, new OpcaoMenu("Alterar nome do perfil", this::alterarNomePerfil));
        opcoes.put(6, new OpcaoMenu("Deletar perfil", this::deletarPerfil));
        opcoes.put(7, new OpcaoMenu("Regras", this::mostrarRegras));
        opcoes.put(8, new OpcaoMenu("Sair", this::sair));
    }
    
    // Exibe o menu principal e executa o comando da opção escolhida.
        public void iniciar(){
        executando = true;
        
        while(executando){
            System.out.println("=== Bem-vindo(a) ao TrucoBarato! ===");
            
            // Monta o menu a partir das opções cadastradas.
            opcoes.forEach((numero, opcao) ->
                    System.out.println("[" + numero + "] " + opcao.descricao));
            
            int numero = Input.lerInt("Escolha uma opcao: ");
            OpcaoMenu escolhida = opcoes.get(numero);
            
            if (escolhida == null) {
                System.out.println("Opcao invalida!");
            } else {
                // O menu não sabe o que a opção faz: só manda executar.
                escolhida.command.executar();
            }
        }
    }
    
    // Encerra o menu.
    private void sair(){
        System.out.println("Encerrando jogo...");
        facade.encerrar();
        executando = false;
    }
    
    // Exibe as regras do jogo.
    private void mostrarRegras(){
        System.out.println("\n=== Regras do TrucoBarato! ===");
        System.out.println("1. Cada jogador recebe 3 cartas por rodada.");
        System.out.println("2. Em cada turno, os dois jogadores jogam uma carta.");
        System.out.println("3. A carta de maior valor vence o turno.");
        System.out.println("4. Em caso de empate, vence o jogador que iniciou o turno.");    
        System.out.println("5. Quem vencer 2 turnos ganha a rodada.");
        System.out.println("6. Quem vencer 5 rodadas vence a partida.");
        System.out.println("7. Para desistir, digite 0 na escolha de carta.");
        System.out.println("Boa sorte e divirta-se!\n");
    }
    
    // Exibe o histórico de partidas anteriormente registradas.
    private void exibirHistorico(){
        List<HistoricoDTO> historico = facade.listarHistorico();
        
        if (historico.isEmpty()) {
            System.out.println("Nenhuma partida registrada.");
            return;
        }
        
        DateTimeFormatter formatter = 
        DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        
        System.out.println("\n=== Historico TrucoBarato! ===");
        
        // Copia para uma lista, que pode ser ordenada.
        List<HistoricoDTO> ordenado = new ArrayList<>(historico);
        
        /* Classe anônima
        * Implementa Comparator
        * Ordena da partida mais recente para a mais antiga.
        */
        
        ordenado.sort(new Comparator<HistoricoDTO>() {
            @Override
            public int compare(HistoricoDTO a, HistoricoDTO b) {
                return b.getJogadaEm().compareTo(a.getJogadaEm());
            }
        });
        
        // Function: recebe um HistoricoDTO e devolve a linha formatada.
        Function<HistoricoDTO, String> formatar = h -> {
            String resultado = Boolean.TRUE.equals(h.getVenceu()) ? "VITORIA" : "DERROTA";
            
            return "[" + h.getJogadaEm().format(formatter) + "] "
                    + h.getNomeJogador() + " "
                    + h.getPontosJogador() + " x " + h.getPontosMaquina()
                    + " Stuart - " + resultado;
        };
        
        // forEach recebe um Consumer: para cada partida, formata e imprime.
        ordenado.forEach(h -> System.out.println(formatar.apply(h)));
    }
    
    // Exibe todos os perfis cadastrados no sistema.
    private boolean listarPerfis(){
        List<PerfilDTO> perfis = facade.listarPerfis();
         if (perfis == null || perfis.isEmpty()) {
            System.out.println("Nenhum perfil cadastrado.");
            return false;
        }
        
        System.out.println("\n=== PERFIS ===");
        for (PerfilDTO p : perfis) {
            System.out.println(p);
        }
        return true;
    }
    
    // Remove um perfil e seu histórico associado, solicitando confirmação.
    private void deletarPerfil(){
        if(!listarPerfis()) return;
        
        int id = Input.lerInt("Digite o ID para deletar: ");
        
        Optional<PerfilDTO> perfil = facade.buscarJogadorId(id);
        
        if(perfil.isEmpty()){
            System.out.println("ID invalido!");
            return;
        }
        
        
        char confirma = Input.lerChar(
                "Deseja realmente deletar o perfil "
                + perfil.get().getNome()
                + " e seu historico? [S/N] ");
        
        if (confirma != 's') {
            System.out.println("Operacao cancelada.");
            return;
        }
        
        facade.deletarPerfil(id);
        System.out.println("Perfil deletado!");
    }
    
    // Permite o usuário selecionar um perfil previamente cadastrado.
    private void selecionarPerfil(){
        if(!listarPerfis()) return;
        
        int id = Input.lerInt("Digite o ID para selecionar: ");
        
        if (facade.selecionarPerfil(id)) {
            System.out.println("Perfil " + facade.buscarNome().orElse("")
                + " selecionado!");
        } else {
            System.out.println("ID invalido!");
        }
    }
    
    // Permite o usuário alterar o nome de um perfil.
    private void alterarNomePerfil(){
        if(!listarPerfis()) return;
        
        int id = Input.lerInt("Digite o ID do perfil: ");
        
        if(facade.buscarJogadorId(id).isEmpty()){
            System.out.println("ID invalido!");
            return;
        }
        
        String novoNome = Input.lerString("Digite o novo nome: ");
        
        boolean ok = facade.alterarNomePerfil(id, novoNome);
        
        if(ok){
            System.out.println("Nome alterado com sucesso!");
        } else {
            System.out.println("Erro ao alterar nome.");
        }
    }
    
    // Cria um novo perfil de jogador.
    private void criarPerfil(){
        String nome = Input.lerString("Digite o novo nome para seu perfil: ");
        try{
            facade.criarPerfil(nome);
            System.out.println("Perfil " + nome + " criado.");
        } catch (Exception e){
            System.out.println("Erro inesperado ao criar perfil.");
        }
    }
    
    // Inicia um nova partida utilizando o perfil atual selecionado.
    private void iniciarPartida(){
        if (facade.buscarNome().isEmpty()) {
            System.out.println("Selecione um perfil antes de jogar!");
            return;
        }
        
        Input.linha();
        System.out.println("Vamos comecar!");
       
        // Inicia a partida a partir do facade.
        facade.iniciarPartida();
    }
}
