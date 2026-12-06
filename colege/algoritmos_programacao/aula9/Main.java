package colege.algoritmos_programacao.aula9;

import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //tenta ler a entrada válida, senão, trata a exceção de argumentos inválidos
        try (Scanner scanner = new Scanner(System.in)) {
            //para utilizar os dados persistidos ou gravar, PRECISO TER UM OBJETO "VeiculoDAO"
            VeiculoDAO dao = new VeiculoDAO(); //A classe VeiculoDAO é a abstração da persistência dos dados do veículo
            while (true) {
                System.out.println("\n=== CADASTRO DE VEÍCULOS ===\n1 - Cadastrar\n2 - Listar\n3 - Consultar por placa\n4 - Atualizar\n5 - Excluir\n0 - Sair");
                if (!scanner.hasNextLine()) break;
                String opcao = ler(scanner, "Opção: ");
                try {
                    switch (opcao) {
                        //para cada opção, faz a chamada da função especifica do DAO (Data Acess Object)
                        case "1" : System.out.println(dao.cadastrar(lerVeiculo(scanner)) ? "Cadastrado!" : "Placa duplicada.");
                                    break;
                        case "2" : { var lista = dao.listar(); if (lista.isEmpty()) System.out.println("Nenhum veículo."); else lista.forEach(System.out::println); }
                                    break;
                        case "3" : System.out.println(dao.consultar(ler(scanner, "Placa: ")).map(Veiculo::toString).orElse("Não encontrado."));
                                    break;
                        case "4" : System.out.println(dao.atualizar(lerVeiculo(scanner)) ? "Atualizado!" : "Não encontrado.");
                                    break;
                        case "5" : System.out.println(dao.excluir(ler(scanner, "Placa: ")) ? "Excluído!" : "Não encontrado.");
                                    break;
                        case "0" : { return; }
                        default : System.out.println("Opção inválida.");
                    }
                } catch (IllegalArgumentException e) {
                    LogUtil.registrar(opcao.equals("1") ? "CREATE" : opcao.equals("4") ? "UPDATE" : "ENTRADA", "FALHA", e.getMessage());
                    System.out.println("Dados inválidos: " + e.getMessage());
                } catch (IOException e) {
                    System.out.println("Erro de persistência: " + e.getMessage());
                }
            }
        } catch (IOException | ClassNotFoundException e) {
            LogUtil.registrar("INICIALIZAÇÃO", "ERRO", e.getMessage());
            System.err.println("Não foi possível carregar os dados: " + e.getMessage());
        } catch (java.util.NoSuchElementException e) {
            System.err.println("Entrada encerrada.");
        }
    }
    private static String ler(Scanner s, String mensagem) {
        System.out.print(mensagem);
        return s.nextLine();
    }
    //método de classe (por iso é estático), apenas para ler os dados do teclado
    private static Veiculo lerVeiculo(Scanner s) {
        String placa = ler(s, "Placa (chave fixa): ");
        String marca = ler(s, "Marca: ");
        String modelo = ler(s, "Modelo: ");
        int ano = Integer.parseInt(ler(s, "Ano: ").trim());
        return new Veiculo(placa, marca, modelo, ano);
    }
}
