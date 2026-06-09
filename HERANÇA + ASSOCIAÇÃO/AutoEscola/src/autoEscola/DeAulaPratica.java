package autoEscola;
public class DeAulaPratica extends Instrutor{
    private String diaDeFolga;

    public String getDiaDeFolga() {
        return diaDeFolga;
    }

    public void setDiaDeFolga(String diaDeFolga) {
        this.diaDeFolga = diaDeFolga;
    }
    //Construtor
    public DeAulaPratica(String nome, String cpf, String diaDeFolga){
        super(nome, cpf);
        this.diaDeFolga = diaDeFolga;
    }
    public String toString(){
        return "\n Nome:" + getNome() +
                "\n CPF:" + getCpf() +
                "\n Dia de Folga:" + getDiaDeFolga();
    }
}
