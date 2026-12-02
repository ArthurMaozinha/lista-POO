public class Ex01_Retangulo {
    double largura;
    double altura;

    public double area() {

        return altura * largura;
    }
    public double perimetro() {

        return 2 * (altura + largura);
    }
    public double diagonal() {

        return Math.sqrt(Math.pow(altura, 2) + Math.pow(largura, 2));
    }

}
