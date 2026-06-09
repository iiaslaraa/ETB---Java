package exemploPessoa;
public class Testa {
    public static void main(String[] args) {
        Fisica F = new Fisica("Maria", 
                new Endereco("Rua Brasília", 02), "093.324.423-12");
        System.out.println(F);
        Juridica J = new Juridica("João", 
                new Endereco("Rua Alagados", 30), ("038320.323"));
        System.out.println(J);
    }
}
