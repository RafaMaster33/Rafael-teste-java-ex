import java.util.Scanner;
public class Bimestre {
    public static double mediaMassa(double[] arr) {
        double sominhaMassa = 0;
        for (int i = 0; i <= arr.length; i += 1) {
            sominhaMassa += arr[i];
        }
        sominhaMassa = sominhaMassa / arr.length;
        return sominhaMassa;
    }


   


    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double[] listaNotas = new double[4];
        for (int i = 0; i < listaNotas.length ; i++) {
            System.out.println("Digite a nota do " + (i + 1) + "bimestre");
            double nota1 = input.nextDouble();
        }
        double media = mediaMassa(listaNotas);
        System.out.println();
        if (mediaMassa(listaNotas) < 5) {
            System.out.println("situação: reprovado");
        } else{
            System.out.println("situação: Aprovado!!");
        }

        input.close();
        
        
    }
    
}
