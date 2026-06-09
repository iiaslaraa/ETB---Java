package modelo_laticinio;
public class PropriedadeRural {
    private String cidade;
    private String estado;
    protected static Double tamanhoHectares;

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Double getTamanhoHectares() {
        return tamanhoHectares;
    }

    public void setTamanhoHectares(Double tamanhoHectares) {
        this.tamanhoHectares = tamanhoHectares;
    }

    public PropriedadeRural(String cidade, String estado, Double tamanhoHectares) {
        this.cidade = cidade;
        this.estado = estado;
        this.tamanhoHectares = tamanhoHectares;
    }
    public static Double calculaImposto(){
        return (ProdutorRural.calculaValorRecebido() - (tamanhoHectares/ProdutorRural.qtdLeite));
    }
    public String toString(){
        return "\n .... PROPRIEDADE RURAL ...." +
                "\n Cidade:" + getCidade() +
                "\n Estado:" + getEstado() +
                "\n Tamanho Hectares:" + getTamanhoHectares() +
                "\n IMPOSTO:" + calculaImposto();
    }
}
