package HerancaAssociacao;
public class Baleia extends Animal{
    private String especie;

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }
    //Construtor
    public Baleia(int qtdAnos,String especie){
        super (qtdAnos);
        this.especie = especie;
    }
    public String toString(){
        return  "\n ....  DADOS DA BALEIA  ...." +
                "\n Quantidade de Anos:" + getQtdAnos()+
                "\n Espécie:" + getEspecie();
    }
}
