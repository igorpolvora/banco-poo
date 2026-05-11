import java.util.List;

import model.Cliente;
import model.Conta;
import model.ContaCorrente;
import model.ContaPoupanca;
import repository.ContaRepository;
import repository.ContaRepositoryEmMemoria;
import service.BancoService;

/**
 * ╔══════════════════════════════════════════════════╗
 * ║  MAIN: todos os conceitos em ação               ║
 * ║                                                  ║
 * ║  Execute este arquivo e observe no console       ║
 * ║  cada conceito de POO funcionando na prática.    ║
 * ╚══════════════════════════════════════════════════╝
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("══════════════════════════════════════════");
        System.out.println("  SISTEMA BANCÁRIO — POO em Java");
        System.out.println("══════════════════════════════════════════\n");

        // ── 1. ENCAPSULAMENTO: criando clientes com dados protegidos ──────────
        System.out.println("── 1. Criando clientes (Encapsulamento) ──");
        Cliente ana   = new Cliente("Ana Lima",    "12345678901", "ana@email.com");
        Cliente bruno = new Cliente("Bruno Costa", "98765432100", "bruno@email.com");
        Cliente carla = new Cliente("Carla Souza", "11122233344", "carla@email.com");

        // O CPF não pode ser alterado (sem setter) — encapsulamento protege a integridade
        // ana.cpf = "000"; ← erro de compilação: campo privado!
        System.out.println("  " + ana);
        System.out.println("  " + bruno);
        System.out.println("  " + carla);

        // ── 2. HERANÇA + POLIMORFISMO: criando diferentes tipos de conta ──────
        System.out.println("\n── 2. Abrindo contas (Herança + Polimorfismo) ──");

        // Variável do tipo Conta (superclasse) → referencia objetos de subclasses
        // Isso é polimorfismo: a variável "conta" pode ser qualquer tipo de Conta
        Conta cc1 = new ContaCorrente(ana,   1_000.00, 500.00); // com cheque especial
        Conta cc2 = new ContaCorrente(bruno,   500.00);          // sem cheque especial
        Conta cp1 = new ContaPoupanca(carla, 2_000.00, 0.006);   // 0,6% ao mês

        // ── 3. INJEÇÃO DE DEPENDÊNCIA: montando o serviço ────────────────────
        System.out.println("\n── 3. Iniciando serviço do banco ──");
        ContaRepository repositorio = new ContaRepositoryEmMemoria();
        BancoService banco = new BancoService("Banco POO", repositorio);

        banco.cadastrar(cc1);
        banco.cadastrar(cc2);
        banco.cadastrar(cp1);

        // ── 4. OPERAÇÕES com tratamento de exceções ───────────────────────────
        System.out.println("\n── 4. Operações financeiras ──");

        banco.depositar(cc1.getNumero(), 500.00);
        banco.sacar    (cc2.getNumero(), 200.00);
        banco.transferir(cc1.getNumero(), cp1.getNumero(), 300.00);

        // Tenta sacar mais do que tem — lança SaldoInsuficienteException
        System.out.println("\n[Tentativa de saque sem saldo:]");
        banco.sacar(cc2.getNumero(), 9_999.00); // ← capturado no service

        // ── 5. GENERICS: busca por tipo de conta ─────────────────────────────
        System.out.println("\n── 5. Generics: busca por tipo ──");
        List<ContaCorrente> correntes = banco.buscarPorTipo(ContaCorrente.class);
        List<ContaPoupanca> poupancas = banco.buscarPorTipo(ContaPoupanca.class);
        System.out.println("  Contas correntes: " + correntes.size());
        System.out.println("  Contas poupança : " + poupancas.size());

        // ── 6. POLIMORFISMO em ação: taxas mensais ────────────────────────────
        System.out.println("\n── 6. Polimorfismo: aplicando taxas mensais ──");
        // O mesmo método, mas ContaCorrente desconta e ContaPoupanca rende
        banco.aplicarTaxasMensais();

        // ── 7. STREAMS: extrato e relatório ──────────────────────────────────
        banco.imprimirExtrato(cc1.getNumero());
        banco.imprimirExtrato(cp1.getNumero());

        banco.relatorioGeral();

        // ── 8. ENUM em uso ────────────────────────────────────────────────────
        System.out.println("── 8. Enum com comportamento ──");
        enums.TipoTransacao[] tipos = enums.TipoTransacao.values();
        for (enums.TipoTransacao t : tipos) {
            System.out.println("  " + t.formatar(150.00));
        }
    }
}
