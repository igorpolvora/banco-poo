package model;

/**
 * ╔══════════════════════════════════════════════════╗
 * ║  CONCEITO: ENCAPSULAMENTO                        ║
 * ║  Atributos são private → só acessíveis via       ║
 * ║  getters/setters, que controlam o acesso.        ║
 * ╚══════════════════════════════════════════════════╝
 */
public class Cliente {

    // ENCAPSULAMENTO: atributos privados — ninguém acessa diretamente de fora
    private String nome;
    private String cpf;
    private String email;

    // CONSTRUTOR: inicializa o objeto com dados obrigatórios
    public Cliente(String nome, String cpf, String email) {
        // Validação dentro do construtor — protege o objeto desde a criação
        if (nome == null || nome.isBlank())  throw new IllegalArgumentException("Nome não pode ser vazio.");
        if (cpf == null  || cpf.length() != 11) throw new IllegalArgumentException("CPF inválido.");

        this.nome  = nome;
        this.cpf   = cpf;
        this.email = email;
    }

    // GETTER: lê o valor de forma controlada
    public String getNome()  { return nome; }
    public String getCpf()   { return cpf; }
    public String getEmail() { return email; }

    // SETTER com validação: ninguém pode colocar um e-mail inválido
    public void setEmail(String email) {
        if (email == null || !email.contains("@"))
            throw new IllegalArgumentException("E-mail inválido.");
        this.email = email;
    }

    // CPF não tem setter — após criado, não pode mudar (imutabilidade intencional)

    @Override
    public String toString() {
        // Mostra o CPF mascarado por segurança (ex: 123.***.456)
        String cpfMascarado = cpf.substring(0, 3) + ".***.***." + cpf.substring(9);
        return "Cliente{nome='" + nome + "', cpf=" + cpfMascarado + "}";
    }
}
