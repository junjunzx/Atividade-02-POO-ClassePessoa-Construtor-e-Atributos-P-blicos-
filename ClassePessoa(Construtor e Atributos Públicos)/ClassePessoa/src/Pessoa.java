public class Pessoa {
    public String nome;
    public int idade;
    
    public Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }
    
    public static void main(String[] args) {
        Pessoa p1 = new Pessoa("Maria", 25);
        Pessoa p2 = new Pessoa("João", 30);
        
        System.out.println("Nome: " + p1.nome + ", Idade: " + p1.idade);
        System.out.println("Nome: " + p2.nome + ", Idade: " + p2.idade);
    }
}

