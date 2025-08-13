import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int num1 = 0;
        int num2 = 0;
        int resultado = 0;
        String sinal = "";
        System.out.println("Olá, vamos calcular!\n digite dois números e eu irei mostrar soma, subtração, multiplicação e divisão: ");
        num1 = scanner.nextInt();
        System.out.println("Agora digite outro número:");
        num2 = scanner.nextInt();
        System.out.println("Digite '/' para dividir '*'para multiplicar '+' para somar e - para subtrair");
        sinal = scanner.next();
        if(sinal.equals("-")){
        resultado = num1 - num2;
        System.out.println("O resultado da subtração do número "+num1+ " - "+num2+" é : "+resultado+" .");
        } else if(sinal.equals("/")){
            resultado = num1 / num2;
            System.out.println("O resultado da divisão do númerp "+num1+" / "+num2+" é: "+resultado+" .");
        } else if(sinal.equals("*")){
            resultado = num1 *num2;
            System.out.println("O resultado da multiplicação do número "+num1+" * "+num2+" é: "+resultado+" .");

        }else if(sinal.equals("+")) {
            resultado = num1 + num2;
            System.out.println("O resultado da soma do número " + num1 + " + " + num2 + " é: " + resultado + " .");
        }

        }
        }
