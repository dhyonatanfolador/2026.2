package colege.algoritmos_programacao.trabalho_final;

import java.util.Scanner;

import colege.algoritmos_programacao.trabalho_final.telas.Cadastro;
import colege.algoritmos_programacao.trabalho_final.telas.Editar;
import colege.algoritmos_programacao.trabalho_final.telas.Excluir;
import colege.algoritmos_programacao.trabalho_final.telas.Listar;

//  o projeto está dividido em classes por função: model (filme),
// dao (acesso ao banco), connection (conexão) e telas 

// inicia o programa, mostra o menu e chama as tela
public class Principal {
	public static void main(String[] args) {
		menu();
	}

	// Mostra as opções, le a escolha e abre a tela escolhida
	public static void menu() {
		try (Scanner sca = new Scanner(System.in)) {
			System.out.println("\n\n\n\n");
			System.out.println("===================================");
			System.out.println("          MENU DO SISTEMA          ");
			System.out.println("===================================");
			System.out.println("1 - ADICIONAR NOVO");
			System.out.println("2 - EDITAR FILME");
			System.out.println("3 - DELETAR");
			System.out.println("4 - LISTAR FILMES");
			System.out.println("5 - FECHAR");
			System.out.println("===================================");
			System.out.print("OPCAO: ");
			int opcao = sca.nextInt();

			// Cada opção cria o objeto da tela e chama o metodo que faz a ação
			switch (opcao) {
			case 1:
				new Cadastro().novo();
				break;
			case 2:
				new Editar().update();
				break;
			case 3:
				new Excluir().delete();
				break;
			case 4:
				new Listar().listar();
				break;
			case 5:
				sair();
				break;
			default:
				// Opção que não existe e avisa e volta pro menu
				System.out.println("\n\n\n\n");
				System.out.println("=============!ATENCAO!=============");
				System.out.println("NAO CONSEGUIMOS TERMINAR A OPERACAO");
				System.out.println("===================================");
				menu();
				break;
			}
		}
	}

	public static void sair() {
		System.out.println("\n\n\n\n");
		System.out.print("FINALIZANDO O SISTEMA. . .");
	}
}