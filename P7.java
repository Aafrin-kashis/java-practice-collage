import java .util.Scanner;
class P7 {
    public static void main(String[] args) {
        int a,b,z;
        Scanner obj=new Scanner (System.in);

        System.out.println("Enter first no: ");
        a=obj.nextInt();

        System.out.println("Enter @nd no: ");
        b=obj.nextInt();

       z= (a>b) ? a:b;
       System.out.println("Greatest no is: "+z);
       obj.close();
    }
}