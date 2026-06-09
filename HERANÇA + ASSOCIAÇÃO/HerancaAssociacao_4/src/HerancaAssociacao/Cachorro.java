package HerancaAssociacao;
public class Cachorro extends Animal{
    private String nome;
    private Fisica fisica;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Fisica getFisica() {
        return fisica;
    }

    public void setFisica(Fisica fisica) {
        this.fisica = fisica;
    }
    //Construtor
    public Cachorro(int qtdAnos, String nome, Fisica fisica){
        super(qtdAnos);
        this.nome = nome;
        this.fisica = fisica;
    }
    public String toString(){
        return  "\n ..... DADOS DO CACHORRO ...." +
                "\n Quantidade de Anos:" + getQtdAnos() +
                "\n Nome:" + getNome() +
                "\n Física:" + getFisica();
    }
}
