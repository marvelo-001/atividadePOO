package aula.poo.aula1;

public class ClientePJ extends Cliente{
    private String CNPJ;

    public ClientePJ(String nome, String CNPJ){
        super(nome,CNPJ);
        this.CNPJ = CNPJ;
    }
    public String getCNPJ() {
        return CNPJ;
    }
    public void setCNPJ(String CNPJ) {
        this.CNPJ = CNPJ;
    }
}
