import java.util.Scanner;

public class fact {
    public static void main(String[] args) {
        int n,fact=1;
        System.out.println("enter a number");
        Scanner obj = new Scanner(System.in);
        n=obj.nextInt();
        for(int i=1;i<=n;i++){
            fact=fact*i;

        }
        System.out.println("The Factorial Number of "+n+ "  is  " + fact);
    }
    
}
