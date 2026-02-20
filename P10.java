import java.util.Scanner;
class P8 {
    public static void main(String[] args) {
        int s=0,n;
        Scanner obj=new Scanner (System.in);
        System.out.println("Enter any no: ");
        n=obj.nextInt();

        for(int i=1; i<=n; i++) {
        System.out.println("Sum of series is: "+s);
        }
        obj.close();
    }
}