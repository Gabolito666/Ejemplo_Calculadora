public class Calculadora {

    //Atributos . Propiedades
    private float valor1;
    float valor2;

    //Metodos
        public Calculadora() {
    }

    public Calculadora(float valor1, float valor2) {
        this.valor1 = valor1;
        this.valor2 = valor2;
    }

    public float suma(){
            float s;
            s = this.valor1 + this.valor2;
            return s;
    }

    public float resta(){
            float r = this.valor1 - this.valor2;
            return r;
    }

    public float multiplicacion() {
            float m = this.valor1 * valor2;
            return m;
    }

    public float division() {
        float d;
        if (this.valor2 != 0) {
            d = valor1 / valor2;
        }
        else {
            System.out.println("\nDivision por cero");
            d = 0;
        }
        return d;
    }

    public double potencia (){
            double p = 0;

            for (int i =2; i <= valor2; i++) {
                p = valor1 * valor1;
            }

            return p;
    }

    public float getValor1() {
        return valor1;
    }

    public void setValor1(float valor1) {
        this.valor1 = valor1;
    }

    public float getValor2() {
        return valor2;
    }

    public void setValor2(float valor2) {
        this.valor2 = valor2;
    }
}


