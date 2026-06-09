package interface_4;
public class Tenis extends Calcado implements InterCusto{
    private String marca;
    private int tamanho;
    protected static Double precoTenis;
    private DeSapatoFeminino deSapatoFeminino;
    private DeSapatoMasculino deSapatoMasculino;

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getTamanho() {
        return tamanho;
    }

    public void setTamanho(int tamanho) {
        this.tamanho = tamanho;
    }

    public Double getPrecoTenis() {
        return precoTenis;
    }

    public void setPrecoTenis(Double precoTenis) {
        this.precoTenis = precoTenis;
    }

    public DeSapatoFeminino getDeSapatoFeminino() {
        return deSapatoFeminino;
    }

    public void setDeSapatoFeminino(DeSapatoFeminino deSapatoFeminino) {
        this.deSapatoFeminino = deSapatoFeminino;
    }

    public DeSapatoMasculino getDeSapatoMasculino() {
        return deSapatoMasculino;
    }

    public void setDeSapatoMasculino(DeSapatoMasculino deSapatoMasculino) {
        this.deSapatoMasculino = deSapatoMasculino;
    }
    //CONSTRUTOR
    public Tenis(String marca, int tamanho, Double precoTenis, DeSapatoFeminino deSapatoFeminino, 
            DeSapatoMasculino deSapatoMasculino, String codigo, String modelo) {
        super(codigo, modelo);
        this.marca = marca;
        this.tamanho = tamanho;
        this.precoTenis = precoTenis;
        this.deSapatoFeminino = deSapatoFeminino;
        this.deSapatoMasculino = deSapatoMasculino;
    }
    public Double precoFinal(){
        return (precoTenis + (precoTenis * 0.27));
    }
    public Double calculaValorCusto(){
        return (precoFinal()-(precoFinal()*PERCTENIS));
    }
    public String toString(){
        return "\n ________________________________" +
                "\n               TÊNIS        " +
                "\n ................................" +
                "\n Código:" + getCodigo() +
                "\n Marca:" + getMarca() +
                "\n Tamanho:" + getTamanho() +
                "\n Modelo:" + getModelo() +
                "\n Preço:" + getPrecoTenis() +
                "\n VALOR DO CUSTO:" + calculaValorCusto() +
                "\n PREÇO FINAL:" + precoFinal() +
                "\n ---------------------------" +
                "\n" + getDeSapatoFeminino() +
                "\n" + getDeSapatoMasculino();
    }
}
