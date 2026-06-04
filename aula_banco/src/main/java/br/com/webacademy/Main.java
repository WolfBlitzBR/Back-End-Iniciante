package br.com.webacademy;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcao;
        do {
            exibirMenu();
            opcao = sc.nextInt();
            sc.nextLine();
            switch (opcao) {
                case 0 -> salvarProduto(sc);
                case 1 -> buscarTodosProdutos();
                case 2 -> buscarProdutoPorId(sc);
                case 3 -> atualizarProduto(sc);
                case 4 -> excluirProduto(sc);
                case 5 -> System.out.println("Saindo do programa...");
                default -> System.out.println("Opção inválida");
            }
        } while (opcao != 5);
        sc.close();
    }

    public static void exibirMenu() {
        System.out.println("\n### Menu de Operações ###");
        System.out.println("0. Salvar novo produto");
        System.out.println("1. Buscar todos os produtos");
        System.out.println("2. Buscar produto por ID");
        System.out.println("3. Atualizar produto");
        System.out.println("4. Excluir produto");
        System.out.println("5. Sair do programa");
        System.out.print("Escolha uma opção: ");
    }

    public static void salvarProduto(Scanner sc) {
        System.out.println("\n### Criar novo produto ###");
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.print("Quantidade: ");
        int quantidade = sc.nextInt();
        System.out.print("Valor: ");
        Double valor = sc.nextDouble();
        sc.nextLine();

        Produto produto = new Produto(nome, quantidade, valor);
        ProdutoDAO produtoDAO = new ProdutoDAO();
        try {
            produtoDAO.salvar(produto);
            System.out.println("Produto criado com sucesso!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void buscarTodosProdutos() {
        System.out.println("\n### Buscar Todos ###");
        ProdutoDAO produtoDAO = new ProdutoDAO();
        try {
            List<Produto> produtos = produtoDAO.buscarTodos();
            if (produtos != null && !produtos.isEmpty()) {
                System.out.println("Lista de produtos:");
                for (Produto produto : produtos) {
                    System.out.println("ID: " + produto.id() + " | Nome: " + produto.nome() + " | Quantidade: " + produto.quantidade() + " | Valor: " + produto.valor());
                }
            } else {
                System.out.println("Nenhum produto encontrado");
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    public static void buscarProdutoPorId(Scanner sc) {
        System.out.println("\n### Buscar Produto por ID ###");
        System.out.print("Digite o ID do produto: ");
        Long id = sc.nextLong();
        sc.nextLine();
        ProdutoDAO produtoDAO = new ProdutoDAO();
        try {
            Produto produto = produtoDAO.buscarPorId(id);
            if (produto != null) {
                System.out.println("Produto encontrado:");
                System.out.println("ID: " + produto.id());
                System.out.println("Nome: " + produto.nome());
                System.out.println("Quantidade: " + produto.quantidade());
                System.out.println("Valor: " + produto.valor());
            } else {
                System.out.println("Produto não encontrado");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void atualizarProduto(Scanner sc) {
        System.out.println("\n### Atualizar produto ###");
        System.out.print("Digite o ID do produto que deseja atualizar: ");
        Long id = sc.nextLong();
        sc.nextLine();
        ProdutoDAO produtoDAO = new ProdutoDAO();
        try {
            Produto produtoExistente = produtoDAO.buscarPorId(id);
            if (produtoExistente != null) {
                System.out.print("Novo nome (atual: " + produtoExistente.nome() + "): ");
                String nome = sc.nextLine();
                System.out.print("Nova quantidade (atual: " + produtoExistente.quantidade() + "): ");
                int quantidade = sc.nextInt();
                System.out.print("Novo valor (atual: " + produtoExistente.valor() + "): ");
                Double valor = sc.nextDouble();
                sc.nextLine();
                Produto produtoAtualizado = new Produto(id, nome, quantidade, valor);
                try {
                    produtoDAO.atualizar(produtoAtualizado);
                    System.out.println("Produto atualizado com sucesso!");
                } catch (Exception e) {
                    System.err.println(e.getMessage());
                }
            } else {
                System.out.println("Produto não encontrado");
            }

        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }
    
    public static void excluirProduto(Scanner sc) {
        System.out.println("\n### Excluir Produto ###");
        System.out.print("Digite o ID do produto que deseja excluir: ");
        Long id = sc.nextLong();
        ProdutoDAO produtoDAO = new ProdutoDAO();
        try {
            Produto produtoExistente = produtoDAO.buscarPorId(id);
            if (produtoExistente != null) {
                produtoDAO.excluir(id);
                System.out.println("Produto excluído com sucesso!");
            } else {
                System.out.println("Produto não encontrado");
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }
}