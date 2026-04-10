package exercicio23;

import java.util.Scanner;

public class Exercicio23 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       
        System.out.print("digite o número inicial: ");
        int atual = sc.nextInt(); 
        System.out.print("digite o número final: ");
        int fim = sc.nextInt();
        
        int soma = 0; 
        while (atual <= fim) {
            soma = soma + atual; 
            atual = atual + 1;   
        }
        
        System.out.println("a soma de todos os números na faixa é: " + soma);
        
        sc.close();
    }
}