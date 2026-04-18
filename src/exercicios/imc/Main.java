package exercicios.imc;

public class Main {
    public static void main(String[] args){
        Paciente p = new Paciente();
        p.altura = 1.74;
        p.peso = 89;

        IMC imc = p.calcularIMC();
        System.out.println("Abaixo do peso ideal: " + imc.abaixoDoPesoIdeal);
        System.out.println("Peso ideal: " + imc.pesoIdeal);
        System.out.println("Obeso: " + imc.obeso);
        System.out.println("Grau obesidade: " + imc.grauObesidade);
    }
}

