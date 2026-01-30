import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner =new Scanner(System.in);
        int escolha;
        do {

            //pegar a resposta do usuario de qual conta ele quer
            System.out.println("Bem vindo a tabuada escolha, uma opção");
            System.out.println("Divisão: 1, multiplicação: 2, soma: 3, subrtração: 4 ");
            System.out.println("Escolha 0 para sair");
            escolha = scanner.nextInt();
            //Escolher as opções
            if (escolha==1){
                divs();
            } else if (escolha ==2) {
                multi();
            } else if (escolha==3) {
                som();
            } else if (escolha ==4) {
                sub();
            }
        }while (escolha!=0);


        }
        private static void sub(){
            Scanner scanner =new Scanner(System.in);
            System.out.println("Escolha um numero para se calcular");
            int sub1= scanner.nextInt();
            for (int i = 10; i >=1 ; i--){
                System.out.println(sub1+ "-" + i + "=" + (sub1 - i));
            }

        }
        private static void som(){
            Scanner scanner =new Scanner(System.in);
            System.out.println("Escolha um numero para se calcular ");
            int som1 = scanner.nextInt();
            for (int i =1; i <=10; i++){
                System.out.println(som1+ "+" + i + "="+ (som1 + i));
            }

        }
        private static void divs(){
            Scanner scanner =new Scanner(System.in);
            System.out.println("Escolha um numero para se calcular ");
            int divs1 =scanner.nextInt();
            for (int i =0; i<=10; i++){}
        }
        private static void multi(){
            Scanner scanner =new Scanner(System.in);
            System.out.println("Escolha um numero para se calcular ");
            int mult1 =scanner.nextInt();
            for (int i =0; i<=10; i++){
                System.out.println(mult1 + "X" + i + "=" + (mult1 * i));
            }
        }
    }
