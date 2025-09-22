public class App {
    public static void main(String[] args) throws Exception {
         Endereco endereco1 = new Endereco("Fenda do Bikini", 123);
        Endereco endereco2 = new Endereco("Minha Casa Minha Vida", 456);
        
        
        Pessoa pessoa1 = new Pessoa("Zé Pilintra", 65, endereco1);
        Pessoa pessoa2 = new Pessoa("Dona Neide", 70, endereco2);
        
        
        System.out.println("=== DADOS DA PESSOA 1 ===");
        pessoa1.mostrarDados();
        
        System.out.println("=== DADOS DA PESSOA 2 ===");
        pessoa2.mostrarDados();
    }
}
