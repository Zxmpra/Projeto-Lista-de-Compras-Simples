package application;

import java.util.ArrayList;
import java.util.Scanner;

public class Projeto_ListaDeCompras {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int decisao = 0;
		ArrayList<String> listaProduto = new ArrayList<>();
		ArrayList<Double> listaPrecoProduto = new ArrayList<>();

		System.out.print("\n===== LISTA DE COMPRAS =====\n");

		while (decisao != 4) {
			System.out.print("\n===== MENU =====\n");

			System.out.print("\n[1]- Cadastrar produtos\n[2]- Remover produto\n[3]- Exibir lista\n[4]- Sair");
			System.out.print("\n-> Escolha: ");
			decisao = sc.nextInt();
			
			if (decisao == 1) {
				
				char continuar = 'S';
				sc.nextLine();
				
				while (continuar == 'S' || continuar == 's') {
					
					System.out.print("\n-> Digite o nome do produto: ");
					String nome = sc.nextLine();
					System.out.printf("\n|'%s' adicionado com sucesso!|\n", nome);
					
					System.out.print("\n-> Digite o preço do produto R$ ");
					double preco = sc.nextDouble();
					System.out.printf("\n|'%s' custando R$ %.2f foi adicionado com sucesso!|\n", nome, preco);
					sc.nextLine();
					
					listaProduto.add(nome);
					listaPrecoProduto.add(preco);
					
					System.out.print("\n||Deseja cadastrar mais algum produto? (S/N): ");
					continuar = sc.next().charAt(0);
					sc.nextLine();
				}
				
				System.out.print("\n-> Produtos cadastrados com sucesso!\n");
				}
			else if (decisao == 2) {
				
				if (listaProduto.isEmpty()) {
					
					System.out.print("\n-> Sua lista está vazia!");
				}
				else {
					
					for (int i = 0; i < listaProduto.size(); i++) {
						
						System.out.printf("[%d] - %s (R$ %.2f)\n", (i + 1), listaProduto.get(i), listaPrecoProduto.get(i));
					}
					
					System.out.print("\n-> Digite o índice do produto que deseja remover: ");
					int indice = sc.nextInt();
					sc.nextLine();
					
					indice = indice - 1;
					
					if (indice >= 0 && indice < listaProduto.size()) {
						
						String produtoRemovido = listaProduto.remove(indice);
						listaPrecoProduto.remove(indice);
						
						System.out.println("\n\"" + produtoRemovido + "\" foi removido com sucesso!");
					}
					else {
						System.out.print("\n-> Não possível remover o produto com esse índice!");
					}
				}
			}
			else if (decisao == 3) {
				
				if (listaProduto.isEmpty()) {
					
					System.out.print("\n-> Sua lista está vazia!");
				}
				else {
					
					System.out.print("\n===== EXIBINDO LISTA =====\n");
					
					double total = 0;
					
					for (int i = 0; i < listaProduto.size(); i++) {
						
						String nome = listaProduto.get(i);
						double preco = listaPrecoProduto.get(i);
						
						System.out.printf("%d. %s - R$ %.2f\n", (i + 1), nome, preco);
						total += preco;
					}
					
					System.out.println("--------------------------------");
			        System.out.printf("TOTAL DA COMPRA: R$ %.2f\n", total);
			        System.out.println("================================");
				}
			}
			else if (decisao == 4) {
				
				System.out.print("\n===== ENCERRANDO LISTA DE COMPRAS =====\n");
				break;
			}
		}
	}
}
