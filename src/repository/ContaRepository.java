package repository;

import java.util.List;
import java.util.Optional;
import model.Conta;

public interface ContaRepository {

    void salvar(Conta conta);

    // Optional: sinaliza que pode não encontrar nada (evita null)
    Optional<Conta> buscarPorNumero(String numero);

    List<Conta> listarTodas();

    List<Conta> listarAtivas();

    void remover(String numero);

    // DEFAULT METHOD (Java 8+): implementação padrão na própria interface
    default boolean existe(String numero) {
        return buscarPorNumero(numero).isPresent();
    }
}
