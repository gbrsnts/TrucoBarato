package model.DAO;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 * PADRÃO SINGLETON
 * 
 * @author gbrsnts
 */
public class JpaUtil {
    
    // Unidade de persistência.
    private static final String UNIDADE = "trucoPU";
    
    private static JpaUtil instancia;
    
    private final EntityManagerFactory fabrica;
    
    private JpaUtil(){
        fabrica = Persistence.createEntityManagerFactory(UNIDADE);
    }
    
    // Cria a fábrica somente na primeira chamada.
    public static JpaUtil getInstancia(){
        if (instancia == null){
            instancia = new JpaUtil();
        }
        return instancia;
    }
    
    public EntityManager criarEntityManager(){
        return fabrica.createEntityManager();
    }
    
    
    // Fecha a fábrica e a conexão com o banco ao encerrar o jogo.
    public void fechar(){
        if (fabrica.isOpen()){
            fabrica.close();
        }
    }
}
