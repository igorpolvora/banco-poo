package repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import model.Conta;

/**
 * ╔══════════════════════════════════════════════════╗
 * ║  CONCEITO: IMPLEMENTAÇÃO DE INTERFACE            ║
 * ║                                                  ║
 * ║  Esta classe IMPLEMENTA o contrato definido      ║
 * ║  em ContaRepository. Se amanhã quisermos         ║
 * ║  salvar em banco de dados, criamos outra         ║
 * ║  implementação — o BancoService não muda nada.   ║
 * ╚══════════════════════════════════════════════════╝
 */
public class ContaRepositoryEmMemoria implements ContaRepository {

    // HashMap<K, V>: Generics garantem tipo seguro em compile-time
    // K = número da conta (String), V = objeto Conta
    private final Map<String, Conta> armazenamento = new HashMap<>();

    @Override
    public void salvar(Conta conta) {
        armazenamento.put(conta.getNumero(), conta);
    }

    @Override
    public Optional<Conta> buscarPorNumero(String numero) {
        // Optional.ofNullable: retorna Optional com valor ou Optional.empty()
        return Optional.ofNullable(armazenamento.get(numero));
    }

    @Override
    public List<Conta> listarTodas() {
        return new ArrayList<>(armazenamento.values()); // cópia defensiva
    }

    @Override
    public List<Conta> listarAtivas() {
        // STREAM API + LAMBDA: filtra, coleta e retorna
        return armazenamento.values().stream()
                .filter(Conta::isAtiva)          // method reference
                .collect(Collectors.toList());
    }

    @Override
    public void remover(String numero) {
        armazenamento.remove(numero);
    }
}
