package HerancaAssociacao;
public class TestaTudo {
    public static void main(String[] args) {
        Juridica J = new Juridica ("James", 
                new Telefone(61, "8445-7829"), "252300");
        System.out.println(J);
        
        Baleia B = new Baleia(7,"Jubarte");
        System.out.println(B);
        
        Cachorro C = new Cachorro(13, "Thor", 
                new Fisica("Arthur", 
                        new Telefone(61, "8289-3099"), "063.213.123-45", 
                        new Profissao("Engenheiro", 6000.0)));
        System.out.println(C);
    }
    
}
