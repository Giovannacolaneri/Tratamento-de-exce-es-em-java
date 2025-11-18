import java.util.Scanner;

public class TratamentoExcecoes {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            // Leitura do primeiro número
            System.out.print("Digite o primeiro número: ");
            String entrada1 = sc.nextLine();

            // Conversão da string para inteiro (pode gerar NumberFormatException)
            int num1 = Integer.parseInt(entrada1);

            // Leitura do segundo número
            System.out.print("Digite o segundo número: ");
            String entrada2 = sc.nextLine();

            // Conversão da string para inteiro
            int num2 = Integer.parseInt(entrada2);

            // Divisão (pode gerar ArithmeticException se num2 for zero)
            int resultado = num1 / num2;

            System.out.println("Resultado da divisão: " + resultado);

        } catch (NumberFormatException e) {
            // Tratamento de erro ao converter texto para número
            System.out.println("Erro: você digitou algo que não é um número válido!");

        } catch (ArithmeticException e) {
            // Tratamento de divisão por zero
            System.out.println("Erro: não é possível dividir por zero!");

        } catch (Exception e) {
            // Tratamento genérico (qualquer outro erro inesperado)
            System.out.println("Ocorreu um erro inesperado: " + e.getMessage());

        } finally {
            // Bloco opcional que sempre executa, mesmo se ocorrer erro
            System.out.println("Finalizando o programa...");
            sc.close();
        }
    }
}
