package model.DAO;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import model.entity.Identificavel;

/**
 * Implementação de Respositório que salva os dados no banco de dados.
 * 
 * 
 * @author gbrsnts
 */
public abstract class RepositorioJpa<T extends Identificavel<Integer>> implements Repositorio <T, Integer>{
    
    private final Class<T> classe;
    
    protected RepositorioJpa(Class<T> classe){
        this.classe = classe;
    }
    protected <R> R emTransacao(Function<EntityManager, R> operacao){
        EntityManager em = JpaUtil.getInstancia().criarEntityManager();
        EntityTransaction transacao = em.getTransaction();
        try {
            transacao.begin();
            R resultado = operacao.apply(em);
            transacao.commit();
            return resultado;
        } catch (RuntimeException e) {
            if (transacao.isActive()) {
                transacao.rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }
    
    protected <R> R consultar(Function<EntityManager, R> operacao){
        EntityManager em = JpaUtil.getInstancia().criarEntityManager();
        try {
            return operacao.apply(em);
        } finally {
            em.close();
        }
    }
    
    private List<T> buscarTodos(EntityManager em){
        String jpql = "SELECT e FROM " + classe.getSimpleName() + " e";
        return em.createQuery(jpql, classe).getResultList();
    }
    
    @Override
    public T salvar(T entidade){
        return emTransacao(em -> {
            // ID null = entidade nova: INSERT. Senão: UPDATE.
            if (entidade.getId() == null) {
                em.persist(entidade);
                return entidade;
            }
            return em.merge(entidade);
        });
    }
    
    @Override
    public Optional<T> buscarPorId(Integer id){
        return consultar(em -> Optional.ofNullable(em.find(classe, id)));
    }
    
    @Override
    public List<T> listarTodos(){
        return consultar(this::buscarTodos);
    }
    
    @Override
    public boolean removerPorId(Integer id){
        return emTransacao(em -> {
            T entidade = em.find(classe, id);
            if (entidade == null) {
                return false;
            }
            em.remove(entidade);
            return true;
        });
    }
    
    @Override
    public int removerSe(Predicate<T> condicao){
        return emTransacao(em -> {
            List<T> removidas = buscarTodos(em).stream()
                    .filter(condicao)
                    .collect(Collectors.toList());
            removidas.forEach(em::remove);
            return removidas.size();
        });
    }
}