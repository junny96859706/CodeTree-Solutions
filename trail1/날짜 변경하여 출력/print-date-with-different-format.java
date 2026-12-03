import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String today = scanner.next();
        String[] strArr =  today.split("\\.");
         
        System.out.println(strArr[1] + "-" + strArr[2] + "-" + strArr[0]);
        scanner.close();        
    }
}