import java.util.Scanner;
public class Main{
    
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
	    int vetor []= new int [6];
	    
	    vetor[0] = 10;
	    vetor[1] = 20;
	    vetor[2] = 30;
	    vetor[3] = 40;
	    vetor[4] = 50;
	    vetor[5] = 60;
	    
	    int i = 0;
	    int soma = 0;
	    
	    for(i = 0; i< vetor.length; i++){
	        soma += vetor[i];
	}
	System.out.println("a soma é " + " = " + soma);
	  
}
}