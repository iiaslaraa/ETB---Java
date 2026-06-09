package interface_3;
public class Cliente extends Pessoa{
    private Double horasGastas;
    protected static int qtdPaginaImpressa;
    private Impressao impressao;
    private Internet internet;

    public Double getHorasGastas() {
        return horasGastas;
    }

    public void setHorasGastas(Double horasGastas) {
        this.horasGastas = horasGastas;
    }

    public int getQtdPaginaImpressa() {
        return qtdPaginaImpressa;
    }

    public void setQtdPaginaImpressa(int qtdPaginaImpressa) {
        this.qtdPaginaImpressa = qtdPaginaImpressa;
    }

    public Impressao getImpressao() {
        return impressao;
    }

    public void setImpressao(Impressao impressao) {
        this.impressao = impressao;
    }

    public Internet getInternet() {
        return internet;
    }

    public void setInternet(Internet internet) {
        this.internet = internet;
    }

    public Cliente(Double horasGastas, int qtdPaginaImpressa, Impressao impressao, Internet internet, 
            String Cpf, String nome, Endereco endereco) {
        super(Cpf, nome, endereco);
        this.horasGastas = horasGastas;
        this.qtdPaginaImpressa = qtdPaginaImpressa;
        this.impressao = impressao;
        this.internet = internet;
    }
    public String toString(){
        return "\n ___________________________" +
                "\n ........  CLIENTE  ........" +
                "\n Nome:" + getNome() +
                "\n CPF:" + getCpf() +
                "\n Horas Gastas:" + getHorasGastas() +
                "\n Qtd de Páginas Impressas:" + getQtdPaginaImpressa() +
                "\n" + getEndereco() +
                "\n ____________________________" +
                "\n" +
                "\n ____________________________" +
                "\n" + getImpressao() +
                "\n ____________________________" +
                "\n" +
                "\n ____________________________" +
                "\n" + getInternet() +
                "\n ____________________________";
    }
}
