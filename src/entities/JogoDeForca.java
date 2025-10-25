package entities;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

import entities.enums.Categoria;

public class JogoDeForca {
	private ArrayList<Palavra> palavras = new ArrayList<Palavra>();
	private int tentativas = 6;
	private Palavra palavraEscolhida;
	private int acertos = 0;
	private ArrayList<Character> letrasTentadas = new ArrayList<Character>();
	
	//run()
	public void run() {
		Scanner sc = new Scanner(System.in);
		carregaInformacoes();
		this.palavraEscolhida = sorteiaPalavra();
		char[] palavraEmCaracteres = new char[this.palavraEscolhida.getTexto().length()];
		formaPalavra(palavraEmCaracteres);
		String categoriaDaPalavra = this.palavraEscolhida.getCategoria().toString();
		
		System.out.println("REGRA: USE CAPSLOCK");
		System.out.println("***Bem vindo ao Jogo de Forca***");
		do {
			System.out.println("Pista: "+categoriaDaPalavra);
			mostraPalavra(palavraEmCaracteres);
			
			System.out.print("\nChute: ");
			char chute = sc.next().charAt(0);
			if (jaTentou(chute)) {
				System.out.println("Letra "+chute+" ja foi escolhida!");
			}else {
				this.letrasTentadas.add(chute);
				if (verificaResposta(chute, palavraEmCaracteres)) {
					System.out.println("Muito bem, continue assim!");
				}else {
					System.out.println("Sinto muito, você errou!");
					this.tentativas--;
				}
			}	
			desenhaBoneco();
		}while(this.tentativas > 0 && this.acertos != this.palavraEscolhida.getTexto().length());
		
		if (this.tentativas == 0) {
			System.out.println("A palavra era: "+this.palavraEscolhida);
			System.out.println("███████████████████████████\r\n"
					+ "███████▀▀▀░░░░░░░▀▀▀███████\r\n"
					+ "████▀░░░░░░░░░░░░░░░░░▀████\r\n"
					+ "███│░░░░░░░░░░░░░░░░░░░│███\r\n"
					+ "██▌│░░░░░░░░░░░░░░░░░░░│▐██\r\n"
					+ "██░└┐░░░░░░░░░░░░░░░░░┌┘░██\r\n"
					+ "██░░└┐░░░░░░░░░░░░░░░┌┘░░██\r\n"
					+ "██░░┌┘▄▄▄▄▄░░░░░▄▄▄▄▄└┐░░██\r\n"
					+ "██▌░│██████▌░░░▐██████│░▐██\r\n"
					+ "███░│▐███▀▀░░▄░░▀▀███▌│░███\r\n"
					+ "██▀─┘░░░░░░░▐█▌░░░░░░░└─▀██\r\n"
					+ "██▄░░░▄▄▄▓░░▀█▀░░▓▄▄▄░░░▄██\r\n"
					+ "████▄─┘██▌░░░░░░░▐██└─▄████\r\n"
					+ "█████░░▐█─┬┬┬┬┬┬┬─█▌░░█████\r\n"
					+ "████▌░░░▀┬┼┼┼┼┼┼┼┬▀░░░▐████\r\n"
					+ "█████▄░░░└┴┴┴┴┴┴┴┘░░░▄█████\r\n"
					+ "███████▄░░░░░░░░░░░▄███████\r\n"
					+ "██████████▄▄▄▄▄▄▄██████████\r\n"
					+ "███████████████████████████");
		}else {
			System.out.println("────────────────█████████───────────────\r\n"
					+ "──────────────█████████████─────────────\r\n"
					+ "───────────███████████████████──────────\r\n"
					+ "────────────────────────────────────────\r\n"
					+ "────────████████████████████████────────\r\n"
					+ "────────████████████████████████────────\r\n"
					+ "────────────────────────────────────────\r\n"
					+ "█████████─████████████████████─█████████\r\n"
					+ "█████████─████████████████████─█████████\r\n"
					+ "███───────████████────████████───────███\r\n"
					+ "███───────██████───██───██████───────███\r\n"
					+ "─███──────█████──████────█████──────███─\r\n"
					+ "──███─────████─────██─────████─────███──\r\n"
					+ "───███────████─────██─────████────███───\r\n"
					+ "────███───█████────██────█████───███────\r\n"
					+ "─────███──█████────██────█████──███─────\r\n"
					+ "──────███─███████──────███████─███──────\r\n"
					+ "───────██─████████████████████─██───────\r\n"
					+ "────────█─████████████████████─█────────\r\n"
					+ "────────────────────────────────────────\r\n"
					+ "──────────████████████████████──────────\r\n"
					+ "───────────██████████████████───────────\r\n"
					+ "─────────────██████████████─────────────\r\n"
					+ "───────────────███████████──────────────\r\n"
					+ "────────────────────────────────────────\r\n"
					+ "────────────────█████████───────────────\r\n"
					+ "──────────────█████████████─────────────");
		}
		sc.close();
	}
	
	//carregarInformacoes()
	private ArrayList<Palavra> carregaInformacoes() {
	    CaminhoArquivo caminho = new CaminhoArquivo();
	    String caminhoDoArquivo = caminho.getCaminho();
	    
	    File arquivo = new File(caminhoDoArquivo);
	    if (!arquivo.exists()) {
	        System.out.println("Arquivo não existe");
	        return palavras;
	    }

	    try (BufferedReader br = new BufferedReader(new FileReader(caminhoDoArquivo))){
	        String linha;
	        while((linha = br.readLine()) != null) {
	            String[] dados = linha.split(";");
	            if (dados.length % 2 == 0) {
	                Categoria categoria = Categoria.valueOf(dados[0]);
	                String texto = dados[1];
	                this.palavras.add(new Palavra(texto, categoria));
	            }
	        }

	    } catch (Exception e) {
	        System.out.println("Deu uma excecao");
	        e.printStackTrace();
	    }
	    return palavras;
	}
	
	//verificaInput()
	private boolean verificaResposta(char letra, char[] palavraEmCaracteres) {
		int qtdLetras = 0;
		for (int i = 0; i < palavraEscolhida.getTexto().length(); i++) {
			if (letra == palavraEscolhida.getTexto().charAt(i)) {
				palavraEmCaracteres[i] = letra;
				qtdLetras++;
				this.acertos++;
			}
		}
		
		if (qtdLetras > 0) {
			return true;
		}
		
		return false;
	}
	
	//mostrarTracinhos()
	private void formaPalavra(char[] caracteres) {
		for (int i = 0; i < caracteres.length; i++) {
			caracteres[i] = '_';
		}
	}
	
	//mostraPalavra()
	private void mostraPalavra(char[] caracteres) {
		for (int i = 0; i < caracteres.length; i++) {
			System.out.print(caracteres[i]+" ");
		}
	}
	
	//desenhaBoneco()
	private void desenhaBoneco() {
		switch(this.tentativas) {
			case 6:
				System.out.println("  +---+\r\n"
						+ "  |   |\r\n"
						+ "      |\r\n"
						+ "      |\r\n"
						+ "      |\r\n"
						+ "      |\r\n"
						+ "=========");
				break;
			case 5:
				System.out.println("  +---+\r\n"
						+ "  |   |\r\n"
						+ "  O   |\r\n"
						+ "      |\r\n"
						+ "      |\r\n"
						+ "      |\r\n"
						+ "=========");
				break;
			case 4:
				System.out.println("  +---+\r\n"
						+ "  |   |\r\n"
						+ "  O   |\r\n"
						+ "  |   |\r\n"
						+ "      |\r\n"
						+ "      |\r\n"
						+ "=========");
				break;
			case 3:
				System.out.println("  +---+\r\n"
						+ "  |   |\r\n"
						+ "  O   |\r\n"
						+ " /|   |\r\n"
						+ "      |\r\n"
						+ "      |\r\n"
						+ "=========");
				break;
			case 2:
				System.out.println("  +---+\r\n"
						+ "  |   |\r\n"
						+ "  O   |\r\n"
						+ " /|\\  |\r\n"
						+ "      |\r\n"
						+ "      |\r\n"
						+ "=========");
				break;
			case 1:
				System.out.println("  +---+\r\n"
						+ "  |   |\r\n"
						+ "  O   |\r\n"
						+ " /|\\  |\r\n"
						+ " /    |\r\n"
						+ "      |\r\n"
						+ "=========");
				break;
			case 0:
				System.out.println("  +---+\r\n"
						+ "  |   |\r\n"
						+ "  O   |\r\n"
						+ " /|\\  |\r\n"
						+ " / \\  |\r\n"
						+ "      |\r\n"
						+ "=========");
				break;
			default:
				System.out.println("Não deveria cair aqui");
		}
	}
	
	//sorteiaPalavra()
	private Palavra sorteiaPalavra() {
		Random r = new Random();
		Palavra palavra = this.palavras.get(r.nextInt(this.palavras.size()));
		return palavra;
	}
		
	//jaTentou()
	private boolean jaTentou(char chute) {
		if (this.letrasTentadas.contains(chute)) {
			return true;
		}
		return false;
	}
	
	//palavra escolhida
	//palavra mostrada (tracinhos)
	//tentativa da pessoa
	//verifica tentativa (char)
	//se acertou
		//a respectiva letra é mostrada nos tracinhos
	//se errou
		//evolui o boneco enforcado
	
	
	//
	
}
