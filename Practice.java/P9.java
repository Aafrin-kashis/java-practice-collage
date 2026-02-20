import java.util.Scanner;
class P8{
    public static void main(String[] args) {
        int i=1,s=0,n;
        Scanner obj=new Scanner(System.in);
        System.out.print("Enter limit of series: ");
        n=obj.nextInt();

        do{
            s=s+i;
            System.out.println("Sum of series 1 to n: "+s);
            i++;
        } while(i<=n);
        obj.close();
    }
}