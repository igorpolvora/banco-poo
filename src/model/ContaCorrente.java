package model;

/**
 * ╔══════════════════════════════════════════════════╗
 * ║  CONCEITO: HERANÇA + POLIMORFISMO (subclasse 1)  ║
 * ║                                                  ║
 * ║  ContaCorrente HERDA tudo de Conta e             ║
 * ║  IMPLEMENTA os métodos abstratos com sua         ║
 * ║  própria lógica de negócio.                      ║
 * ╚══════════════════════════════════════════════════╝
 */
public class ContaCorrente extends Conta {

    // Atributo exclusivo da ContaCorrente (não existe em ContaPoupanca)
    private final double limiteChequeEspecial;

    // ─── Construtor usa super() para inicializar a superclasse ───────────────
    public ContaCorrente(Cliente titular, double saldoInicial, double limiteChequeEspecial) {
        super(titular, saldoInicial); // obrigatório: chama o construtor de Conta
        this.limiteChequeEspecial = limiteChequeEspecial;
    }

    // Construtor alternativo sem cheque especial (sobrecarga)
    public ContaCorrente(Cliente titular, double saldoInicial) {
        this(titular, saldoInicial, 0.0); // chama o construtor acima
    }

    // ─── POLIMORFISMO: implementações específicas desta subclasse ────────────

    @Override
    public double getTaxa() {
        return 12.90; // taxa mensal fixa da conta corrente
    }

    @Override
    public double getLimiteSaque() {
        // Pode sacar o saldo atual + o limite do cheque especial
        return getSaldo() + limiteChequeEspecial;
    }

    @Override
    public String getTipoConta() {
        return "Corrente";
    }

    // Método próprio desta classe (não existe em ContaPoupanca)
    public double getLimiteChequeEspecial() { return limiteChequeEspecial; }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Cheque especial: R$ %.2f", limiteChequeEspecial);
    }
}
