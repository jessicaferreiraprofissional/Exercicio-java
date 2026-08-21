import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

class Produto {
    private String nome;
    private double preco;
    private String categoria;

    public Produto(String nome, double preco, String categoria) {
        this.nome = nome;
        this.preco = preco;
        this.categoria = categoria;
    }

    public String getNome() { return nome; }
    public double getPreco() { return preco; }
    public String getCategoria() { return categoria; }
}

public class Exercicio01 {

    public static void main(String[] args) {
        List<Produto> estoque = List.of(
            new Produto("Monitor Ultrawide", 1200.0, "Eletrônicos"),
            new Produto("Teclado Mecânico", 350.0, "Eletrônicos"),
            new Produto("Fone Bluetooth", 600.0, "Eletrônicos"),
            new Produto("O Programador Pragmático", 180.0, "Livros"),
            new Produto("Estruturas de Dados", 150.0, "Livros"),
            new Produto("1984", 60.0, "Livros"),
            new Produto("Placa de Vídeo", 3500.0, "Eletrônicos"),
            new Produto("Cadeira Gamer", 900.0, "Móveis")
        );

        Predicate<Produto> ehEletronico = p -> p.getCategoria().equalsIgnoreCase("Eletrônicos");
        Predicate<Produto> ehLivro = p -> p.getCategoria().equalsIgnoreCase("Livros");
        Predicate<Produto> precoMaiorQue500 = p -> p.getPreco() > 500.0;


        System.out.println("=== LETRA A: Filtro de Eletrônicos ===");
        System.out.println("-> Tradicional (forEach + if):");
        estoque.forEach(p -> {
            if (p.getCategoria().equals("Eletrônicos")) {
                System.out.println("- " + p.getNome());
            }
        });

        System.out.println("\n-> Moderno (Stream + Filter):");
        estoque.stream()
               .filter(ehEletronico)
               .forEach(p -> System.out.println("- " + p.getNome()));


        System.out.println("\n=== LETRA B: Preços Acima de 500 ===");
        List<Double> precosAltos = estoque.stream()
               .filter(precoMaiorQue500)
               .map(Produto::getPreco)
               .toList();
        
        System.out.println("Lista de preços: " + precosAltos);


        System.out.println("\n=== LETRA C: Total do Estoque de Livros ===");
        double totalLivros = estoque.stream()
               .filter(ehLivro)
               .mapToDouble(Produto::getPreco)
               .sum();
               
        System.out.printf("Valor total em livros: R$ %.2f%n", totalLivros);


        System.out.println("\n=== LETRA F: Lista Apenas com Nomes ===");
        List<String> nomesComLambda = estoque.stream()
               .map(p -> p.getNome())
               .toList();
               
        List<String> nomesComMethodRef = estoque.stream()
               .map(Produto::getNome)
               .toList();
               
        System.out.println("Nomes (Lambda): " + nomesComLambda);
        System.out.println("Nomes (Referência): " + nomesComMethodRef);


        System.out.println("\n=== LETRA E: Testando a Busca (Optional) ===");
        buscarProdutoPorNome(estoque, "Monitor Ultrawide")
            .ifPresent(p -> System.out.printf("Achou: %s custando R$ %.2f%n", p.getNome(), p.getPreco()));

        try {
            buscarProdutoPorNome(estoque, "Gabinete RGB")
                .orElseThrow(() -> new RuntimeException("Produto não encontrado!"));
        } catch (RuntimeException e) {
            System.out.println("Erro esperado disparado: " + e.getMessage());
        }
    }

    public static Optional<Produto> buscarProdutoPorNome(List<Produto> produtos, String nomeBusca) {
        return produtos.stream()
               .filter(p -> p.getNome().equalsIgnoreCase(nomeBusca))
               .findFirst();
    }
}