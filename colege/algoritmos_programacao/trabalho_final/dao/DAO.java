package colege.algoritmos_programacao.trabalho_final.dao;

import java.util.List;
import java.util.Optional;

// Interface com o que todo DAO precisa saber fazer. O DAO é o que conversa
// com o banco por nós, assim as telas não precisam mexer com SQL.

// O <T> deixa a interface servir pra qualquer classe

// Feita com ajuda de IA
public interface DAO<T> {
    
    Optional<T> getbyID(long id);
    
    List<T> getAll();
    
    boolean save(T t);
    
    boolean updatebyID(T t);
    
    boolean deletebyID(T t);
}