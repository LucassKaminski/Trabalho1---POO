public class Calculadora{
    private float num1;
    private float num2;

    public float getNum1() {
        return num1;
    }
    public float getNum2() {
        return num2;
    }

    public void setNum1(float num1) {
        this.num1 = num1;
    }
    public void setNum2(float num2) {
        this.num2 = num2;
    }

    public float adicao(float num1, float num2) {
        float add = num1 + num2;
        System.out.printf("\nResultado da soma: %f", add);
        return add;
    }

    public float subtracao(float num1, float num2){
        float sub = num1 - num2;
        System.out.printf("\nResultado da subtracao: %f", sub);
        return sub;
    }
    public float multiplica(float num1, float num2){
        float mul = num1 * num2;
        System.out.printf("\nResultado da subtracao: %f", mul);
        return mul;
    }
    public float divisao(float num1, float num2){
        if (num2 != 0){
            float div = num1 / num2;
            System.out.printf("\nResultado da subtracao: %f", div);
        }
        return 0;
    }
}

