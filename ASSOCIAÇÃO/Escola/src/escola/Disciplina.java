package escola;
public class Disciplina {
    private String nome;
    private String modelo;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    //Construtor
    public Disciplina(String nome, String modelo){
        this.nome = nome;
        this.modelo = modelo;
    }
    public String toString(){
        return "\n Nome: " + getNome()+
                "\n Modelo: " + getModelo();
    }
}
