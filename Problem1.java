package logicbuilding;
import java.util.Scanner;
public class Problem1 {

	public static void main(String[] args) {
		

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of X: ");
        int x = sc.nextInt();

        System.out.print("Enter value of Y: ");
        int y = sc.nextInt();

        int t;

        t = y;	
        y = x;
        x = t;

        System.out.println("After Swapping");
        System.out.println("X = " + x);
        System.out.println("Y = " + y);
        System.out.println("URK23CS1252");

        sc.close();

	}

}
