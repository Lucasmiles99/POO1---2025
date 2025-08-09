package poo;

import java.util.Scanner;

public class numeros {
	public static void main(String[] args) {
		
	}
    private int valor;

    public void lerNumero() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite um número: ");
        valor = scanner.nextInt();

    public void exibirNumero() {
        System.out.println("O número informado foi: " + valor);
    }
}
}
}