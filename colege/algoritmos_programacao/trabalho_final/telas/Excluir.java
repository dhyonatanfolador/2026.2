package colege.algoritmos_programacao.trabalho_final.telas;

import java.util.Scanner;

import colege.algoritmos_programacao.trabalho_final.Principal;
import colege.algoritmos_programacao.trabalho_final.dao.FilmeDAO;
import colege.algoritmos_programacao.trabalho_final.model.Filme;

// Tela de exclusão que pede o ID e apaga o filme do banco
public class Excluir {

	public void delete() {
		try (Scanner scanner = new Scanner(System.in); Scanner leitor = new Scanner(System.in)) {

			System.out.println("\n\n\n\n\n");
			System.out.println("=================================");

			// Qual filme vai ser apagado, buscado pelo ID diretamente
			System.out.print("DIGITE O ID DO FILME: ");
			int number = scanner.nextInt();

			FilmeDAO filmedao4 = new FilmeDAO();
			Filme filme4 = new Filme();
			filme4.setId(number);

			// Manda o DAO apagar do banco
			filmedao4.deletebyID(filme4);

			System.out.println("\n\n\n\n");
			System.out.println("=============!ATENCAO!=============");
			System.out.println("    FILME EXCLUIDO COM SUCESSO!    ");
			System.out.println("===================================");
			System.out.print("APERTE 'ENTER' PARA SAIR");
			@SuppressWarnings("unused")
			String enter = leitor.nextLine();

			// volta pro menu
			Principal.menu();
		}
	}
}