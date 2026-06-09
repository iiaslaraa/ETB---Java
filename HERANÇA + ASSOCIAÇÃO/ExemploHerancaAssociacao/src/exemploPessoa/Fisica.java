package exemploPessoa;
public class Fisica extends Pessoa{
    private String cpf;

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
    //Construtor
    public Fisica(String nome, Endereco endereco, String cpf){
        super(nome, endereco);
        this.cpf = cpf;
    }
    public String toString(){
        return "\n >>> Dados da Pessoa Física <<<" +
                "\n Nome:" + getNome()+
                "\n CPF:" + getCpf()+
                "\n --- Dados do Endereço da Pessoa Física ---" + getEndereco();

    }
}
