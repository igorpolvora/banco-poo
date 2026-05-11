package model;

/**
 * ╔══════════════════════════════════════════════════╗
 * ║  CONCEITO: HERANÇA + POLIMORFISMO (subclasse 2)  ║
 * ║                                                  ║
 * ║  Mesma superclasse (Conta), comportamento        ║
 * ║  completamente diferente — isso é polimorfismo.  ║
 * ╚══════════════════════════════════════════════════╝
 */
public class ContaPoupanca extends Conta {

    private final double taxaRendimento; // % mensal de rendimento
    private static final double LIMITE_SAQUE_DIARIO = 5_000.0;

    public ContaPoupanca(Cliente titular, double saldoInicial, double taxaRendimento) {
        super(titular, saldoInicial);
        if (taxaRendimento < 0) throw new IllegalArgumentException("Taxa não pode ser negativa.");
        this.taxaRendimento = taxaRendimento;
    }

    // Construtor com taxa padrão da poupança (0,5% ao mês)
    public ContaPoupanca(Cliente titular, double saldoInicial) {
        this(titular, saldoInicial, 0.005);
    }

    // ─── POLIMORFISMO: comportamento completamente diferente da ContaCorrente ─

    @Override
    public double getTaxa() {
        return 0.0; // poupança não cobra taxa mensal
    }

    @Override
    public double getLimiteSaque() {
        return Math.min(getSaldo(), LIMITE_SAQUE_DIARIO); // não tem cheque especial
    }

    @Override
    public String getTipoConta() {
        return "Poupança";
    }

    /**
     * SOBRESCRITA com lógica própria:
     * Na poupança, aplicarTaxaMensal() RENDE dinheiro em vez de cobrar.
     */
    @Override
    public void aplicarTaxaMensal() {
        double rendimento = getSaldo() * taxaRendimento;
        depositar(rendimento); // aproveita o método herdado
    }

    public double getTaxaRendimento() { return taxaRendimento; }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Rendimento: %.1f%% a.m.", taxaRendimento * 100);
    }
}
