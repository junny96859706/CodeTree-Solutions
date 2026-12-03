import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String koreaNum = scanner.next();
        String[] strArr =  koreaNum.split("-");
         
        System.out.println(strArr[0] + strArr[1]);
        scanner.close();        
    }
}