package interface_4;
public class Sandalia extends Calcado implements InterCusto{
    private String material;
    private String cor;
    protected static Double precoSandalia;
    private DeSapatoFeminino deSapatoFeminino;

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public Double getPrecoSandalia() {
        return precoSandalia;
    }

    public void setPrecoSandalia(Double precoSandalia) {
        this.precoSandalia = precoSandalia;
    }

    public DeSapatoFeminino getDeSapatoFeminino() {
        return deSapatoFeminino;
    }

    public void setDeSapatoFeminino(DeSapatoFeminino deSapatoFeminino) {
        this.deSapatoFeminino = deSapatoFeminino;
    }
    //CONSTRUTOR
    public Sandalia(String material, String cor, Double precoSandalia, DeSapatoFeminino deSapatoFeminino, 
            String codigo, String modelo) {
        super(codigo, modelo);
        this.material = material;
        this.cor = cor;
        this.precoSandalia = precoSandalia;
        this.deSapatoFeminino = deSapatoFeminino;
    }
    public Double precoFinal(){
        return (precoSandalia + (precoSandalia * 0.31));
    }
    public Double calculaValorCusto(){
        return (precoFinal()-(precoFinal()*PERCSANDALIA));
    }
    public String toString(){
        return "\n ________________________________" +
                "\n             SANDÁLIA    " +
                "\n ................................" +
                "\n Código:" + getCodigo() +
                "\n Cor:" + getCor() +
                "\n Material:" + getMaterial() +
                "\n Modelo:" + getModelo() +
                "\n Preço:" + getPrecoSandalia() +
                "\n PREÇO FINAL:" + precoFinal() +
                "\n CUSTO:" + calculaValorCusto() +
                "\n" + getDeSapatoFeminino();
    }
}
