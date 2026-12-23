package Desafios;

import java.util.Random;
import java.util.Scanner;

public class DesafioJogoAdivinhacao {
    public static void main(String[] args) {
        int numeroAleatorio = new Random().nextInt(10);
        int quantidadeTentativas = 0;
        Scanner leitura = new Scanner(System.in);


        System.out.println("Adivinhe o número");
        int tentativa = leitura.nextInt();

        while (tentativa != numeroAleatorio) {
            System.out.println("Tentativa errada!\nTente novamente ");
            tentativa = leitura.nextInt();
            quantidadeTentativas++;

            if (tentativa == numeroAleatorio) 
                System.out.println("Você acertou, o valor é: " + numeroAleatorio);
            else if (tentativa < numeroAleatorio)
                System.out.println("Tentativa menor que o número");
            else 
                System.out.println("Tentativa maior que o número");
            
        }

    }
}
