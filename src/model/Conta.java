package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import enums.TipoTransacao;
import exception.SaldoInsuficienteException;

/**
 * ╔══════════════════════════════════════════════════╗
 * ║  CONCEITOS: ABSTRAÇÃO + HERANÇA + POLIMORFISMO   ║
 * ║                                                  ║
 * ║  • abstract class: não pode ser instanciada      ║
 * ║    diretamente — serve de molde para subclasses  ║
 * ║  • abstract method: obriga subclasses a          ║
 * ║    implementar sua própria versão                ║
 * ║  • template method: método concreto que          ║
 * ║    chama métodos abstratos (padrão GoF)          ║
 * ╚══════════════════════════════════════════════════╝
 */
public abstract class Conta {

    // ─── Atributos compartilhados por TODOS os tipos de conta ────────────────
    private static int proximoNumero = 1000; // static: contador global de contas

    private final String numero;          // final: imutável após criação
    private final Cliente titular;
    private double saldo;
    private boolean ativa;

    // Histórico de transações: List<String> usa Generics
    private final List<String> extrato = new ArrayList<>();

    // ─── Construtor ──────────────────────────────────────────────────────────
    protected Conta(Cliente titular, double saldoInicial) {
        this.numero  = String.valueOf(proximoNumero++); // gera número único
        this.titular = titular;
        this.saldo   = saldoInicial;
        this.ativa   = true;
        registrar(TipoTransacao.DEPOSITO, saldoInicial, "Abertura de conta");
    }

    // ─── Métodos ABSTRATOS: cada subclasse define sua própria lógica ─────────

    // POLIMORFISMO: ContaCorrente e ContaPoupanca terão taxas diferentes
    public abstract double getTaxa();

    // POLIMORFISMO: cada tipo de conta pode ter limites diferentes de saque
    public abstract double getLimiteSaque();

    // Nome amigável do tipo de conta
    public abstract String getTipoConta();

    // ─── Template Method: fluxo fixo, detalhes delegados às subclasses ───────
    /**
     * PADRÃO TEMPLATE METHOD:
     * O algoritmo de saque é sempre o mesmo (validar → debitar → registrar).
     * O que muda é o "getLimiteSaque()" — cada subclasse define o seu.
     */
    public final void sacar(double valor) {
        validarAtiva();
        if (valor <= 0)
            throw new IllegalArgumentException("Valor de saque deve ser positivo.");
        // Unifica o limite em uma única verificação (saldo + cheque especial, ou limite diário)
        if (valor > getLimiteSaque())
            throw new SaldoInsuficienteException(saldo, valor);

        saldo -= valor;
        registrar(TipoTransacao.SAQUE, valor, "Saque");
    }

    public final void depositar(double valor) {
        validarAtiva();
        if (valor <= 0)
            throw new IllegalArgumentException("Valor de depósito deve ser positivo.");
        saldo += valor;
        registrar(TipoTransacao.DEPOSITO, valor, "Depósito");
    }

    // Transferência usa polimorfismo: qualquer Conta pode receber
    public final void transferir(double valor, Conta destino) {
        validarAtiva();
        if (valor <= 0)
            throw new IllegalArgumentException("Valor de transferência deve ser positivo.");
        if (valor > saldo)
            throw new SaldoInsuficienteException(saldo, valor);

        saldo -= valor;
        destino.saldo += valor;

        String desc = "→ " + destino.getTitular().getNome();
        registrar(TipoTransacao.TRANSFER, valor, desc);
        destino.registrar(TipoTransacao.DEPOSITO, valor, "← " + titular.getNome());
    }

    // Aplica a taxa mensal (cada subclasse tem a sua)
    public void aplicarTaxaMensal() {
        validarAtiva();
        double taxa = getTaxa();
        if (taxa > 0) {
            saldo -= taxa;
            registrar(TipoTransacao.SAQUE, taxa, "Taxa mensal: " + getTipoConta());
        }
    }

    // ─── Getters ─────────────────────────────────────────────────────────────
    public String getNumero()     { return numero; }
    public Cliente getTitular()   { return titular; }
    public double getSaldo()      { return saldo; }
    public boolean isAtiva()      { return ativa; }

    // Retorna cópia imutável do extrato (ninguém mexe na lista original)
    public List<String> getExtrato() { return Collections.unmodifiableList(extrato); }

    public void encerrar() { this.ativa = false; }

    // ─── Métodos privados de suporte ─────────────────────────────────────────
    private void validarAtiva() {
        if (!ativa) throw new IllegalStateException("Conta " + numero + " está encerrada.");
    }

    private void registrar(TipoTransacao tipo, double valor, String descricao) {
        String horario = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM HH:mm"));
        String linha   = String.format("[%s] %-16s %s | Saldo: R$ %.2f",
                horario, descricao, tipo.formatar(valor), saldo);
        extrato.add(linha);
    }

    // ─── toString ────────────────────────────────────────────────────────────
    @Override
    public String toString() {
        return String.format("[%s] Conta %s | Titular: %s | Saldo: R$ %.2f | %s",
                getTipoConta(), numero, titular.getNome(), saldo,
                ativa ? "Ativa" : "Encerrada");
    }
}
