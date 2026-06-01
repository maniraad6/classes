package modelo;

public class cliente {

    private String cpf;
    private String nome;
    private String endereco;
    private String telefone;
    private String email;

    public cliente(String cpf, String nome, String endereco,
                    String telefone, String email) {

        this.cpf = cpf;
        this.nome = nome;
        this.endereco = endereco;
        this.telefone = telefone;
        this.email = email;
    }

    public String getCpf() {
        return cpf;
    }

    public String getNome() {
        return nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getEmail() {
        return email;
    }

    
}
