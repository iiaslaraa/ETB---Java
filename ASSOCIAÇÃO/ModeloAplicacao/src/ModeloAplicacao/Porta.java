package ModeloAplicacao;
public class Porta {
    private String lado;

    public String getLado() {
        return lado;
    }

    public void setLado(String lado) {
        this.lado = lado;
    }
    //Construtor
    public Porta(String lado){
        this.lado = lado;
    }
    public String toString(){
        return "\n Lado:" + getLado();
    }
}
