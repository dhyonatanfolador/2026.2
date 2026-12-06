package colege.algoritmos_programacao.trabalho_final.telas;

import java.util.Scanner;

import colege.algoritmos_programacao.trabalho_final.Principal;
import colege.algoritmos_programacao.trabalho_final.dao.FilmeDAO;
import colege.algoritmos_programacao.trabalho_final.model.Filme;

// pergunta os dados do filme e salva no banco

public class Cadastro {

	public void novo() {
		try (Scanner scanner = new Scanner(System.in)) {
			//criando objetos das classes Filme e FilmeDAO
			Filme filme = new Filme();
			FilmeDAO filmedao = new FilmeDAO();

			System.out.println("\n\n\n\n\n");
			System.out.println("=================================");

			// Le o que o usuario digta
			System.out.print("DIGITE O GENERO DO FILME: ");
			String genero = scanner.nextLine();

			System.out.print("DIGITE O TITULO DO FILME: ");
			String titulo = scanner.nextLine();

			System.out.print("DIGITE A DURACAO DO FILME: ");
			int duracao = scanner.nextInt();

			// guardando os dados no objeto pelos métodos set
			filme.setGenero(genero);
			filme.setTitulo(titulo);
			filme.setDuracao(duracao);
			filmedao.save(filme);

			System.out.println("=================================");
			System.out.print("APERTE 'ENTER' PARA SAIR");
			@SuppressWarnings("unused")
			String enter = scanner.nextLine();

			// Volta pro menu
			Principal.menu();
		}
	}
}