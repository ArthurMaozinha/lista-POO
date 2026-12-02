import java.util.Scanner;

public class Ex01_main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Ex01_Retangulo retangulo = new Ex01_Retangulo();
        retangulo.altura = sc.nextDouble();
        retangulo.largura = sc.nextDouble();

        System.out.printf("Área: %.2f%n" , retangulo.area());
        System.out.printf("perimetro: %.2f%n" , retangulo.perimetro());
        System.out.printf("diagonal: %.2f%n" , retangulo.diagonal());



    }

}
