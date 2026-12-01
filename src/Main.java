import controller.TrucoFacade;
import view.game.ViewMenu;

/**
 * Classe principal para iniciar a aplicação.
 * 
 * @author gbrsnts
 */
public class Main {
    public static void main(String[] args) {
        // Instancia o Facade principal do sistema
        TrucoFacade facade = new TrucoFacade();
        
        // Instancia a View de Menu
        ViewMenu menu = new ViewMenu(facade);
        
        // Inicia a execução da aplicação
        menu.iniciar();
    }
}