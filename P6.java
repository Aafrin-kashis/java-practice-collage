import java.util.Scanner;
class P6{
    public static void main(String[] args) {
        int a,b,choice;
        Scanner obj=new Scanner(System.in);

        System.out.println("Enter first no: ");
        a=obj.nextInt();

        System.out.println("Enter Second no: ");
        b=obj.nextInt();

        System.out.println("Enter your choice");
         choice=obj.nextInt();

         switch (choice) {
            case 1:
                System.out.println("Addition is: "+(a+b));
                break;
             case 2:
                System.out.println("Subtraction is: "+(a-b));
                break;
             case 3:
                System.out.println("Multiplication is: "+(a*b));
                break;
             case 4:
                System.out.println("Division is: "+(a/b));
                break;        
            default:
                System.out.println("This choice is not valid");
                break;
         }
             obj.close();
    }
}