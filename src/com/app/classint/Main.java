package com.app.classint;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {

		ReprodutorMusical meuRep = new ReprodutorMusical();
		AparelhoTelefonico apTel= new AparelhoTelefonico();
		NavegadorInternet navInt = new NavegadorInternet();


		Scanner scanner = new Scanner(System.in);

		int n;
		System.out.println("Simulação de funções de IPhone com divisão em três classes:");
		System.out.println("Reprodutor Musical: ");
		System.out.println(" 1 para tocar, 2 para pausar e 3 para selecionar música. \n");
		System.out.println("Aparelho Telefonico: ");
		System.out.println(" 4 para ligar, 5 para atender e 6 para iniciar correio de voz. \n");
		System.out.println("Navegador de Internet: ");
		System.out.println(" 7 para exibir página, 8 para atualizar página e 9 para iniciar nova aba. \n");
		
		
		do {
			System.out.println("\n Digite função requerida ou 0 para sair: ");
			n = scanner.nextInt();

			switch(n) {
			case 0:
				System.out.println("Saindo. ");
				scanner.close();
				System.exit(0);
			case 1:
				meuRep.tocar();
				break;
			case 2:	   
				meuRep.pausar();
				break;
			case 3:   
				meuRep.selecionarMusica();
				break;
			case 4:
				apTel.ligar();
				break;
			case 5:
				apTel.atender();
				break;
			case 6:
				apTel.iniciarCorreioVoz();
				break;
			case 7:
				navInt.exibirPagina();
				break;
			case 8:
				navInt.atualizarPagina();
				break;
			case 9:
				navInt.adicionarNovaAba();
				break;
			}

		}while(n!=0);
	}


}