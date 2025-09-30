package aula.poo.aula1;

public class Cliente{
    private String nome;
    private String email; // isso vai impedir de ser chamdo essa variavel fora da classe, oq pode ser resolvido com get

    public Cliente(String nome, String cpf) {
        this.nome = nome;
        this.email = cpf;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
}
