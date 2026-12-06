package colege.algoritmos_programacao.trabalho_final.telas;

import java.util.ArrayList;
import java.util.Scanner;

import colege.algoritmos_programacao.trabalho_final.Principal;
import colege.algoritmos_programacao.trabalho_final.dao.FilmeDAO;
import colege.algoritmos_programacao.trabalho_final.model.Filme;

// Busca os filmes no banco, ordena pelo ID e mostra na tela.

// Feita por mim, com ajuda da IA pra corrigir a lógica, encaixar o
// insertion sort e formatar o ID com 3 dígitos.
public class Listar {

	public void listar() {
		try (Scanner scanner = new Scanner(System.in)) {
			FilmeDAO filmedao = new FilmeDAO();
			ArrayList<Filme> listfilmes;

			// Pega todos os filmes do banco
			listfilmes = (ArrayList<Filme>) filmedao.getAll();

			System.out.println("\n\n\n\n");
			System.out.println("===================================");
			System.out.println("          LISTA DE FILMES          ");
			System.out.println("===================================");

			if (listfilmes.isEmpty()) {
				System.out.println("NENHUM FILME CADASTRADO");
			} else {

				// Ordenação por ID: pega um filme de cada vez e
				// encaixa na posição certa entre os que já estão ordenados
				for (int i = 1; i < listfilmes.size(); i++) {
					Filme chave = listfilmes.get(i);
					int j = i - 1;
					// Empurra pra frente quem tem ID maior que o da vez
					while (j >= 0 && listfilmes.get(j).getId() > chave.getId()) {
						listfilmes.set(j + 1, listfilmes.get(j));
						j--;
					}
					listfilmes.set(j + 1, chave);
				}

				// Mostra os filmes
				for (Object listfilme : listfilmes) {
					Filme filme = (Filme) listfilme;
					System.out.println(String.format("%03d", filme.getId()) 
							+ " - " + filme.getTitulo()
							+ " | " + filme.getGenero()
							+ " | " + filme.getDuracao() + " min");
				}
				System.out.println("-----------------------------------");
				System.out.println("TOTAL: " + listfilmes.size() + " FILME(S)");
			}

			System.out.println("===================================");
			System.out.print("APERTE 'ENTER' PARA VOLTAR");
			@SuppressWarnings("unused")
			String enter = scanner.nextLine();

			// Volta pro menu
			Principal.menu();
		}
	}
}