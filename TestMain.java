package homework03;
import java.util.Scanner;

public class TestMain {
    public static void main(String[] args) {
    	
        System.out.print("Enter greeting: ");
        Scanner scanner = new Scanner(System.in);
        String greetInput = scanner.next();
        
        XYZ xyz = new XYZ();
        xyz.FOO();
        
        System.out.println(xyz.DAY(greetInput));
    }
}