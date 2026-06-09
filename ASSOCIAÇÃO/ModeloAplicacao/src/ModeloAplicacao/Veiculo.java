package ModeloAplicacao;
public class Veiculo {
    private String placa;
    private String cor;
    private Motor motor;
    private Roda roda;
    private Porta porta;

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public Motor getMotor() {
        return motor;
    }

    public void setMotor(Motor motor) {
        this.motor = motor;
    }

    public Roda getRoda() {
        return roda;
    }

    public void setRoda(Roda roda) {
        this.roda = roda;
    }

    public Porta getPorta() {
        return porta;
    }

    public void setPorta(Porta porta) {
        this.porta = porta;
    }
    //Construtor
    public Veiculo(String placa, String cor, Motor motor, Roda roda, Porta porta){
        this.placa = placa;
        this.cor = cor;
        this.motor = motor;
        this.roda = roda;
        this.porta = porta;
    }
    public String toString(){
        return "\n >>> DADOS DO VEÍCULO <<<" +
                "\n Placa:" + getPlaca()+
                "\n Cor:" + getCor()+
                "\n" +
                "\n ...  DADOS DO MOTOR  ..." + getMotor()+
                "\n" +
                "\n ...  DADOS DA RODA   ..." + getRoda()+
                "\n" + 
                "\n ...  DADOS DA PORTA  ..." + getPorta();
    }
}
