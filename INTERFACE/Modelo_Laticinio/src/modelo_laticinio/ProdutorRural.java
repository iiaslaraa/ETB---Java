package modelo_laticinio;
public class ProdutorRural implements InterValorLeite{
    private String nome;
    private int codigo;
    protected static int qtdLeite;
    private NotaFiscal notaFiscal;
    private Vaca vaca;
    private Ovelha ovelha;
    private PropriedadeRural propriedadeRural;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public int getQtdLeite() {
        return qtdLeite;
    }

    public void setQtdLeite(int qtdLeite) {
        this.qtdLeite = qtdLeite;
    }

    public NotaFiscal getNotaFiscal() {
        return notaFiscal;
    }

    public void setNotaFiscal(NotaFiscal notaFiscal) {
        this.notaFiscal = notaFiscal;
    }

    public Vaca getVaca() {
        return vaca;
    }

    public void setVaca(Vaca vaca) {
        this.vaca = vaca;
    }

    public Ovelha getOvelha() {
        return ovelha;
    }

    public void setOvelha(Ovelha ovelha) {
        this.ovelha = ovelha;
    }

    public PropriedadeRural getPropriedadeRural() {
        return propriedadeRural;
    }

    public void setPropriedadeRural(PropriedadeRural propriedadeRural) {
        this.propriedadeRural = propriedadeRural;
    }

    public ProdutorRural(String nome, int codigo, int qtdLeite, NotaFiscal notaFiscal, Vaca vaca, 
            Ovelha ovelha, PropriedadeRural propriedadeRural) {
        this.nome = nome;
        this.codigo = codigo;
        this.qtdLeite = qtdLeite;
        this.notaFiscal = notaFiscal;
        this.vaca = vaca;
        this.ovelha = ovelha;
        this.propriedadeRural = propriedadeRural;
    }
    
    public static Double calculaValorRecebido(){
        return (qtdLeite*InterValorLeite.VALOR);
    }
    public String toString(){
        return  "\n ________________________" +
                "\n .... PRODUTOR RURAL ...." +
                "\n Nome:" + getNome() +
                "\n Código:" + getCodigo() +
                "\n Quantidade de Leite:" + getQtdLeite() +
                "\n VALOR RECEBIDO:" + calculaValorRecebido() +
                "\n" +
                "\n ------------------------" +
                "" + getNotaFiscal() +
                "\n ________________________" +
                "\n" + getPropriedadeRural() +
                "\n" + getVaca() +
                "\n" + getOvelha();
    }
}
