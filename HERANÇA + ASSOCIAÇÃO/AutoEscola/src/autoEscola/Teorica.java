package autoEscola;
public class Teorica extends Aula{
    private String conteudo;

    public String getConteudo() {
        return conteudo;
    }

    public void setConteudo(String conteudo) {
        this.conteudo = conteudo;
    }
    //Construtor
    public Teorica(String data, String conteudo){
        super(data);
        this.conteudo = conteudo;
    }
    public String toString(){
        return "\n Data:" + getData() +
                "\n Conteúdo:" + getConteudo();
    }
}
