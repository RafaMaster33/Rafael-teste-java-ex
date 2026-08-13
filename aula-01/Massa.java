
public class Massa {
    public static void main(String[] args) {
        System.out.println("top demaizi");
        

        for (int i = 1; i <= 20; i += 1) {

            if (i == 20 && i % 2 == 0) {
                System.out.print(i);
           
            }else if (i % 2 == 0){
                System.out.print(i + ",");
            }
            
        }
    }
}