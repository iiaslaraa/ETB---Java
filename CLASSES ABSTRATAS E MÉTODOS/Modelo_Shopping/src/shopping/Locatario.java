package shopping;
public class Locatario {
    private String nome;
    private String codigo;
    protected static Double taxaCondominio;
    private Contrato contrato;
    private Endereco endereco;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Double getTaxaCondominio() {
        return taxaCondominio;
    }

    public void setTaxaCondominio(Double taxaCondominio) {
        this.taxaCondominio = taxaCondominio;
    }

    public Contrato getContrato() {
        return contrato;
    }

    public void setContrato(Contrato contrato) {
        this.contrato = contrato;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public Locatario(String nome, String codigo, Double taxaCondominio, Contrato contrato, Endereco endereco) {
        this.nome = nome;
        this.codigo = codigo;
        this.taxaCondominio = taxaCondominio;
        this.contrato = contrato;
        this.endereco = endereco;
    }
    public String toString(){
        return "\n ________________________" +
                "\n ...... LOCÁTARIO ......" +
                "\n Nome:" + getNome() +
                "\n Código:" + getCodigo() +
                "\n Taxa de Condomínio:" + getTaxaCondominio() +
                "\n" + getContrato() +
                "\n" + getEndereco() +
                "\n ________________________";
    }
}
