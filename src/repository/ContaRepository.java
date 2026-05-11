package repository;

import java.util.List;
import java.util.Optional;

import model.Conta;

/**
 * ╔══════════════════════════════════════════════════╗
 * ║  CONCEITOS: INTERFACE + SOLID (D e I)            ║
 * ║                                                  ║
 * ║  • Interface = contrato puro: define O QUE       ║
 * ║    fazer, não COMO fazer.                        ║
 * ║  • Dependency Inversion (D do SOLID): o          ║
 * ║    BancoService dependerá desta interface,       ║
 * ║    não de uma implementação concreta.            ║
 * ║  • Interface Segregation (I do SOLID):           ║
 * ║    interface pequena e focada em um propósito.   ║
 * ╚══════════════════════════════════════════════════╝
 */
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
