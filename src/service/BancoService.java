package service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

import exception.SaldoInsuficienteException;
import model.Conta;
import repository.ContaRepository;

/**
 * ╔══════════════════════════════════════════════════╗
 * ║  CONCEITOS: GENERICS + STREAMS + SOLID           ║
 * ║                                                  ║
 * ║  • Single Responsibility (S): esta classe        ║
 * ║    só orquestra operações bancárias.             ║
 * ║  • Dependency Inversion (D): recebe              ║
 * ║    ContaRepository (interface) no construtor     ║
 * ║    → injeção de dependência manual.              ║
 * ║  • Generics no método buscarPorTipo<T>.          ║
 * ╚══════════════════════════════════════════════════╝
 */
public class BancoService {

    // Depende da INTERFACE, não da implementação concreta (SOLID — D)
    private final ContaRepository repository;
    private final String nomeBanco;

    // INJEÇÃO DE DEPENDÊNCIA: quem cria o BancoService decide qual repositório usar
    public BancoService(String nomeBanco, ContaRepository repository) {
        this.nomeBanco  = nomeBanco;
        this.repository = repository;
    }

    // ─── Operações de conta ───────────────────────────────────────────────────

    public void cadastrar(Conta conta) {
        repository.salvar(conta);
        System.out.printf("[%s] ✓ %s cadastrada: %s%n", nomeBanco, conta.getTipoConta(), conta);
    }

    public Conta buscar(String numero) {
        // Optional: se não encontrar, lança exceção com mensagem clara
        return repository.buscarPorNumero(numero)
                .orElseThrow(() -> new NoSuchElementException("Conta " + numero + " não encontrada."));
    }

    // ─── GENERICS: método que filtra por tipo de conta ───────────────────────
    /**
     * <T extends Conta>: T pode ser qualquer tipo que herde de Conta.
     * Assim, buscarPorTipo(ContaCorrente.class) retorna List<ContaCorrente>.
     */
    public <T extends Conta> List<T> buscarPorTipo(Class<T> tipo) {
        return repository.listarAtivas().stream()
                .filter(c -> tipo.isInstance(c))   // isInstance = instanceof dinâmico
                .map(tipo::cast)                   // cast seguro após o filter
                .collect(Collectors.toList());
    }

    // ─── Operações financeiras com tratamento de exceção ─────────────────────

    public void sacar(String numero, double valor) {
        try {
            Conta conta = buscar(numero);
            conta.sacar(valor);
            System.out.printf("✓ Saque de R$ %.2f na conta %s. Saldo: R$ %.2f%n",
                    valor, numero, conta.getSaldo());
        } catch (SaldoInsuficienteException e) {
            System.out.println("✗ " + e.getMessage());
        }
    }

    public void depositar(String numero, double valor) {
        Conta conta = buscar(numero);
        conta.depositar(valor);
        System.out.printf("✓ Depósito de R$ %.2f na conta %s. Saldo: R$ %.2f%n",
                valor, numero, conta.getSaldo());
    }

    public void transferir(String origem, String destino, double valor) {
        try {
            Conta ctOrigem  = buscar(origem);
            Conta ctDestino = buscar(destino);
            ctOrigem.transferir(valor, ctDestino);
            System.out.printf("✓ Transferência de R$ %.2f: %s → %s%n",
                    valor, origem, destino);
        } catch (SaldoInsuficienteException e) {
            System.out.println("✗ " + e.getMessage());
        }
    }

    // ─── Relatórios com STREAM API ────────────────────────────────────────────

    public void imprimirExtrato(String numero) {
        Conta conta = buscar(numero);
        System.out.println("\n══════════════════════════════════════════");
        System.out.println("  EXTRATO — " + conta);
        System.out.println("──────────────────────────────────────────");
        conta.getExtrato().forEach(System.out::println); // method reference
        System.out.println("══════════════════════════════════════════\n");
    }

    public void aplicarTaxasMensais() {
        System.out.println("\n── Aplicando taxas mensais ──");
        repository.listarAtivas().forEach(c -> {
            double saldoAntes = c.getSaldo();
            c.aplicarTaxaMensal();
            double variacao = c.getSaldo() - saldoAntes;
            String sinal = variacao >= 0 ? "+" : "";
            System.out.printf("  Conta %-6s (%s): %s%.2f%n",
                    c.getNumero(), c.getTipoConta(), sinal, variacao);
        });
    }

    /** Relatório geral usando Streams: agrupa, soma, calcula média */
    public void relatorioGeral() {
        List<Conta> ativas = repository.listarAtivas();
        if (ativas.isEmpty()) { System.out.println("Nenhuma conta ativa."); return; }

        // Agrupa por tipo de conta e conta quantas há de cada
        Map<String, Long> porTipo = ativas.stream()
                .collect(Collectors.groupingBy(Conta::getTipoConta, Collectors.counting()));

        // Soma todos os saldos
        double totalSaldos = ativas.stream()
                .mapToDouble(Conta::getSaldo)
                .sum();

        // Conta com maior saldo
        Conta maisRica = ativas.stream()
                .max(Comparator.comparingDouble(Conta::getSaldo))
                .orElseThrow();

        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.printf( "║  RELATÓRIO — %s%n", nomeBanco);
        System.out.println("╠══════════════════════════════════════════╣");
        porTipo.forEach((tipo, qtd) ->
            System.out.printf("║  %-12s: %d conta(s)%n", tipo, qtd));
        System.out.printf( "║  Total em custódia: R$ %,.2f%n", totalSaldos);
        System.out.printf( "║  Maior saldo: %s (R$ %.2f)%n",
                maisRica.getTitular().getNome(), maisRica.getSaldo());
        System.out.println("╚══════════════════════════════════════════╝\n");
    }
}
