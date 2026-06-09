package modeloBanco;
public class TestaBanco {
    public static void main(String[] args) {
        Fisica F = new Fisica("Maria", "6198343-9424", 5000.0, 10000.0, 2000.0, 
                new Conta(12345, 2500.0, 
                        new Agencia("Banco Itaú", 56789), 
                        new Transacao("Cartão de Débito", 300.0)), 
                new CartaoCredito(987654, "28/04/2026", 300.0,
                        new TransacaoCartao(263719, 300.0)),
                new Endereco("Rua Das Águas", 29, 
                        new Cep("721563-22")),"063.754,736-32" );
        System.out.println(F);
       
    }
    
}
