public class Aluno {
    private String nome;
    private double peso;
    private double altura;

    public Aluno(String nome, double peso, double altura) {
        this.nome = nome;
        this.peso = peso;
        this.altura = altura;
    }

    public String getNome() {
        return nome;
    }

    public double calcularIMC() {
        return peso / (altura * altura);
    }

    public String getStatus() {
        double imc = calcularIMC();

        if (imc < 18.5) {
            return "Abaixo do peso";
        } else if (imc < 25) {
            return "Peso ideal";
        } else if (imc < 30) {
            return "Levemente acima do peso";
        } else if (imc < 35) {
            return "Obesidade grau 1";
        } else if (imc < 40) {
            return "Obesidade grau 2 (Severa)";
        } else {
            return "Obesidade grau 3 (Mórbida)";
        }
    }
}
