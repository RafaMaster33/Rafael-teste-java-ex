import java.util.Scanner;
public class Idade {

    public static int calculoIdade(int idade) {

        int idadeReal = 360 * idade;
        return idadeReal;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int idade = input.nextInt();
        System.out.println("você tem: " + calculoIdade(idade) + "dias");;
        input.close();
    }
}