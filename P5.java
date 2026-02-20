import java.util.Scanner;
class P5 {
    public static void main(String[] args) {
        int n;

        Scanner obj =new Scanner(System.in);
        System.out.println("Enter any no: ");
        n=obj.nextInt();

        if(n>0) {
            System.out.println("No is Posetive");
            if(n%2==0) {
                System.out.println("No is even");
            }
        } else{
            System.out.println("No is Negative");
            obj.close();
        }
    }
}