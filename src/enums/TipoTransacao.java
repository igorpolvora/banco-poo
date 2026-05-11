package enums;

/**
 * ╔══════════════════════════════════════════════════╗
 * ║  CONCEITO: ENUM COM COMPORTAMENTO                ║
 * ║  Enum não é só uma lista de constantes —        ║
 * ║  pode ter atributos, construtor e métodos.       ║
 * ╚══════════════════════════════════════════════════╝
 */
public enum TipoTransacao {

    // Cada constante chama o construtor com seus próprios valores
    DEPOSITO("Depósito",     true,  "+"),
    SAQUE   ("Saque",        false, "-"),
    TRANSFER ("Transferência",false, "↔");

    // Atributos do enum
    private final String descricao;
    private final boolean creditaNoSaldo; // true = aumenta, false = diminui
    private final String simbolo;

    // Construtor privado (obrigatório em enums)
    TipoTransacao(String descricao, boolean creditaNoSaldo, String simbolo) {
        this.descricao       = descricao;
        this.creditaNoSaldo  = creditaNoSaldo;
        this.simbolo         = simbolo;
    }

    public String getDescricao()      { return descricao; }
    public boolean isCreditaNoSaldo() { return creditaNoSaldo; }
    public String getSimbolo()        { return simbolo; }

    // Método com comportamento dentro do enum
    public String formatar(double valor) {
        return String.format("%s %s R$ %.2f", descricao, simbolo, valor);
    }
}
