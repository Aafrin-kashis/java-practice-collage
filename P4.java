import java.util.Scanner;
class P4 {
    public static void main(String[] args) {
        int a,b,c,greatest;
        Scanner obj = new Scanner(System.in);

        System.out.println("Enter first no: ");
        a=obj.nextInt ();

        System.out.println("Enter Second no: ");
        b=obj.nextInt();

        System.out.println("Enter third no: ");
        c=obj.nextInt();

        if(a>b && a>c) {
            greatest=a;
        }
        else if (b>a && b>c) {
            greatest=b;
        } 
        else {
            greatest=c;
        }
        System.out.println("Greatest no is: "+greatest);
        obj.close();
    }
}