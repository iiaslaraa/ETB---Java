package Cachorro;
public class TestaCachorro {
public static void main(String[] args) {
        Cachorro C = new Cachorro("1234", "Rex", "Shitzu", 
                new Filiacao("João", "Maria"), 
                new Proprietario("Cláudio", "QS 07", 
                        new Filiacao ("Arthur", "Ana")));
        System.out.println(C);
    }
    
}
