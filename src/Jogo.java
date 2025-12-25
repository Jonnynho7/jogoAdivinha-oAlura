import java.util.Random;
import java.util.Scanner;

public class Jogo {

    static void main() {
        int geraNumero = new Random().nextInt(101);
        Scanner leitor = new Scanner(System.in);
        int tentativas = 0;
        int numero = 0;

        while(tentativas < 5){
            System.out.println("Adivinhe o número de 0 a 100, você tem 5 chances");
            System.out.println("****************************");
            numero = leitor.nextInt();
            System.out.println(geraNumero);
            tentativas++;

            if (numero == geraNumero){
                System.out.println("Você  ganhou, parabéns!");
            } else {
                System.out.println("PERDEu");
            }
        }

    }
}
