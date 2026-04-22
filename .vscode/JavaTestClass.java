import java.util.Scanner;
public class JavaTestClass {
    public static void main(String[] args) {
        int op, n1, n2;
        System.out.println("\n 1- Add\n 2- Subtract\n 3- Multiply\n 4- Divide");
        System.out.println("Choose Operator:");
        Scanner sc = new Scanner(System.in);
        op = sc.nextInt();
        System.out.println("Enter first no.");
        n1 = sc.nextInt();
        System.out.println("Enter second no.");
        n2 = sc.nextInt();

        int result=0;
        switch(op){
             case 1:
                result= n1+n2;
                break;

            case 2:
                result= n1-n2;
                break;

            case 3:
                result= n1*n2;
                break;

            case 4:
                result= n1/n2;
                break;

            default:
                System.out.println("Entered operator is not valid!");
        }
        System.out.println("Result is:"+result);

    }
}
