import java .util.Scanner;
class P2 {
    public static void main (String args[]) {
        int sal,b;

        Scanner obj=new Scanner (System.in);
        System.out.println("Enter the salary of staff: ");
        sal=obj.nextInt();

        if(sal>= 10000) {
            b=(sal*10)/100;
            sal=sal+b;

        }
        System.out.println("Updated salary is: "+sal);
        obj.close();
    }
}