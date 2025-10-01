public class Triangulo {
    private double lado1;
    private double lado2;
    private double lado3;

    public Triangulo(int lado1, int lado2, int lado3){
        this.lado1 = lado1;
        this.lado2 = lado2;
        this.lado3 = lado3;
    }

    public boolean validaTriangulo(){
        return (lado1 + lado2 > lado3 && lado2 + lado3> lado1 && lado1 + lado3 > lado2);     
    }

    public double areaAtriangulo(){
        double area = 0;
        if (validaTriangulo()){
            double s = (lado1 + lado2 + lado3)/ 2;
            area = Math.sqrt(s * (s - lado1) * (s - lado2) * (s - lado3));
        }
        return area;
    }
    public void exibeInfo(){
        if (validaTriangulo()){
            System.out.printf("\nAREA DO TRIANGULO DE LADOS: %f, %f e %f: %f", lado1, lado2, lado3, areaAtriangulo());
        }
        else {
            System.out.println("Triangulo inválido!");
        }
    }
}
