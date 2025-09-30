package aula.poo.aula1;

public class ClientePF extends Cliente{
    private String CPF;

    public ClientePF(String nome, String CPF){
        super(nome, CPF);
        this.CPF = CPF;
    }
    public String getCPF() {
        return CPF;
    }

    public void setCPF(String CPF) {
        this.CPF = CPF;
    }

}
