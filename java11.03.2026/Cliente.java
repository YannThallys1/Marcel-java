/**
 * Representa um cliente no sistema de aluguel.
 */
public class Cliente {
    private String nomeCompleto;
    private String cpf;             // Usado como identificador para buscas e histórico
    private String telefone;
    private String email;

    /**
     * Construtor para criação de novo cliente com todos os dados obrigatórios.
     */
    public Cliente(String nomeCompleto, String cpf, String telefone, String email) {
        this.nomeCompleto = nomeCompleto;
        this.cpf = cpf;
        this.telefone = telefone;
        this.email = email;
    }

    // Getters e Setters para acesso seguro aos dados
    public String getNomeCompleto() { return nomeCompleto; }
    public void setNomeCompleto(String nomeCompleto) { this.nomeCompleto = nomeCompleto; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    @Override
    public String toString() {
        return "Cliente{" +
                "nome='" + nomeCompleto + '\'' +
                ", cpf='" + cpf + '\'' +
                '}';
    }
}

