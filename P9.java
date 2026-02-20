import java.util.Scanner;
class P9 {
    public static void main(String[] args) {
        int i=1,s=0,n;
        Scanner obj=new Scanner (System.in);
        System.out.println("Enter any no: ");
        n=obj.nextInt();

        do{
            s=s+i;
            System.out.println("Sum of series is: "+s);
             i++;
        }

        while(i<=n) ;
        obj.close();
    }
}