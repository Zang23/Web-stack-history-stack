package view;

import java.util.Scanner;
import controller.HistoricoController;
import model.Pilha;

public class Main {

	public static void main(String[] args) {
		Scanner dados = new Scanner(System.in);
		HistoricoController hc = new HistoricoController();
		Pilha pilha = new Pilha();
		int opc = 0;
		
		StringBuffer buffer =  new StringBuffer();
		
		buffer.append("1- Inserir endereco no historico").append("\n");
		buffer.append("2- Remover o ultimo endereco do historico").append("\n");
		buffer.append("3- Consultar ultimo endereço visitado").append("\n");
		buffer.append("9- SAIR");
		
		
		try {
			while(opc != 9) {
				
				System.out.println(buffer);
				opc = dados.nextInt();
				dados.nextLine();
				switch (opc) {
					case 1:
						System.out.println("Insira o endereco: ");
						String url = dados.nextLine();
						hc.inserirEndereco(pilha, url);
						break;
					case 2:
						hc.removerEndereco(pilha);
						break;
					case 3:
						hc.consultaEndereco(pilha);
						break;
					case 9:
						break;
					default:
						System.err.println("Opcao invalida");
				}
			}
		}catch(Exception e){
			e.printStackTrace();
		}

		
		
	}
	
}
