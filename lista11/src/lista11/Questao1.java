package lista11;
import java.util.Scanner;
public class Questao1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
	 /// Faça uma função que preencha uma matriz com uma sequência de números iniciada
	///por 1 coluna a coluna.
		double [][]matriz=new double [5][4];
		String[]alunos=new String [5];
		int num=0;
		
		alunos[0]="Ana";
		alunos[1]="jaqueline";
		alunos[2]="Cauan";
		alunos[3]="zeze";
		alunos[4]="Afonso";
		
		for(int linha=0;linha<5;linha++) {
			
			System.out.println("************************************");
			System.out.println("Diga as notas do aluno(a)"+ alunos[linha]);
			System.out.println("************************************");
			for(int coluna=0;coluna<4;coluna++) {
				
				System.out.println("digite a nota"+(coluna+1)+":");
				matriz[linha][coluna]=sc.nextDouble();
				
			}
			System.out.println();
		}
		sc.close();
		calcularMedia(matriz,alunos);
		
		}
	public static void calcularMedia(double[][] matriz,String[] alunos) {
		
		double []media=new double[5];
		for(int linha =0;linha<5;linha++) {
			double somaNota=0;
			for(int coluna=0;coluna<4;coluna++) {
				somaNota+= matriz[linha][coluna];
			}
			media[linha]=somaNota/4;
			System.out.println("Media da aluna(o) "+alunos[linha]+" é de "+media[linha]);
		}
		
	}
}
