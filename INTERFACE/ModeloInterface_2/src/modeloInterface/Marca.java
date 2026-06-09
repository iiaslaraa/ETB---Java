package modeloInterface;
public class Marca {
    private String cnpj;
    private String paisOrigem;

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getPaisOrigem() {
        return paisOrigem;
    }

    public void setPaisOrigem(String paisOrigem) {
        this.paisOrigem = paisOrigem;
    }
    //CONSTRUTOR
    public Marca(String cnpj, String paisOrigem) {
        this.cnpj = cnpj;
        this.paisOrigem = paisOrigem;
    }
    public String toString(){
        return  "\n Cnpj:" + getCnpj() +
                "\n País de Origem:" + getPaisOrigem();
    }
}
