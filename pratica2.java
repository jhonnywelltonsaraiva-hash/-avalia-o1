package praticas;

import java.util.Scanner;

public class Pratica2 {
    public static void main(String[] args) {

       //Referência de class Scanner
       Scanner input = new Scanner(System.in);

       //Entradas
       System.out.print("Informe o valor do produto: ");
       Double valorProduto;

       System.out.println("Informe o percentual de desconto: ");
       Integer porcentagem= input.nextInt();

       // Processamento
       Double valorDesconto = (valorProduto / 100) * porcentagem;
       Double valorFinal = valorProduto - valorDesconto;

       //Saídas
       System.out.println("---------------------------------");
       System.out.println("Dados da Venda");
       System.out.println("---------------------------------");
       System.out.printlf("Valor do produto:  RS% .2f \n", valorProduto);
       System.out.printlf("Desconto %d \n", porcentagem);
       System.out.printlf("Valor do Desconto: RS %.2f \n" valorDesconto);
       Ststem.out.printlf("Valor Final: RS %.2f \n" + valorFinal);
    }
}

    