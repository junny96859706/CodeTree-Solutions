import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String time = scanner.next();
        String[] strArr =  time.split(":");
        int hour = Integer.parseInt(strArr[0]); 
        System.out.println(hour+1 + ":" + strArr[1]);
        scanner.close();        
    }
}