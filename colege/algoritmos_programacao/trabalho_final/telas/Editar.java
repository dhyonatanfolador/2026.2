package colege.algoritmos_programacao.trabalho_final.telas;

import java.util.Scanner;

import colege.algoritmos_programacao.trabalho_final.Principal;
import colege.algoritmos_programacao.trabalho_final.dao.FilmeDAO;
import colege.algoritmos_programacao.trabalho_final.model.Filme;

// pede o ID e os novos dados, e atualiza
public class Editar {

	public void update() {
		try (Scanner scanner = new Scanner(System.in);
				Scanner leitor = new Scanner(System.in);
				Scanner scan = new Scanner(System.in)) {

			System.out.println("\n\n\n\n\n");
			System.out.println("=================================");

			// Qual filme vai ser alterado
			System.out.print("DIGITE O ID DO FILME: ");
			int number = scanner.nextInt();

			FilmeDAO filmedao3 = new FilmeDAO();
			Filme filme3 = new Filme();
			filme3.setId(number);

			System.out.println("=================================");

			// Novos dados do filme
			System.out.print("DIGITE O GENERO DO FILME: ");
			String genero = leitor.nextLine();
			filme3.setGenero(genero);

			System.out.print("DIGITE O TITULO DO FILME: ");
			String titulo = scan.nextLine();
			filme3.setTitulo(titulo);

			System.out.print("DIGITE A DURACAO DO FILME: ");
			int duracao = scan.nextInt();
			filme3.setDuracao(duracao);

			// Manda o DAO atualizar no banco
			filmedao3.updatebyID(filme3);

			System.out.println("\n\n\n\n");
			System.out.println("=============!ATENCAO!=============");
			System.out.println("    FILME ALTERADO COM SUCESSO!    ");
			System.out.println("===================================");
			System.out.print("APERTE 'ENTER' PARA SAIR");
			try (Scanner reader = new Scanner(System.in)) {
				@SuppressWarnings("unused")
				String enter = reader.nextLine();

				// Volta pro menu
				Principal.menu();
			}
		}
	}
}