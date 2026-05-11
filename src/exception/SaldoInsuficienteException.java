package exception;

/**
 * ╔══════════════════════════════════════════════════╗
 * ║  CONCEITO: EXCEÇÕES CUSTOMIZADAS                 ║
 * ║  Criamos nossas próprias exceções para           ║
 * ║  comunicar erros de negócio com clareza.         ║
 * ╚══════════════════════════════════════════════════╝
 */

// ─── Saldo insuficiente ──────────────────────────────────────────────────────
// Estende RuntimeException → unchecked (não precisa declarar no throws)
public class SaldoInsuficienteException extends RuntimeException {

    private static final long serialVersionUID = 1L;
	private final double saldoAtual;
    private final double valorSolicitado;

    public SaldoInsuficienteException(double saldoAtual, double valorSolicitado) {
        // Mensagem clara com contexto do erro
        super(String.format(
            "Saldo insuficiente. Disponível: R$ %.2f | Solicitado: R$ %.2f",
            saldoAtual, valorSolicitado
        ));
        this.saldoAtual      = saldoAtual;
        this.valorSolicitado = valorSolicitado;
    }

    // Getters para quem quiser tratar o erro com mais detalhe
    public double getSaldoAtual()      { return saldoAtual; }
    public double getValorSolicitado() { return valorSolicitado; }
}
