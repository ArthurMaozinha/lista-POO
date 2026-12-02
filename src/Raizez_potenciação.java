import java.util.Scanner;

public class Raizez_potenciação {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int x, y;
        int opcao;
        x = sc.nextInt();
        y = sc.nextInt();
        opcao = sc.nextInt();
        if(opcao==0){
            if(x>=0) {
                double raiz = Math.sqrt(x);
                System.out.printf("A raiz de %d é: %.2f", x, raiz);
            }
        }
        else{
            double potencia = Math.pow(x,y);
            System.out.printf("A potencia de %d elevado a %d é: %.2f", x, y, potencia);
        }



    }
}