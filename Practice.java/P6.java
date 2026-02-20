import java .util.Scanner;
class P6 {
    public static void main(String[] args) {
        int Roll_no;
        Scanner obj=new Scanner (System.in);

        System.out.println("Enter the roll no: ");
        Roll_no=obj.nextInt();

        switch(Roll_no) {
            case 101: System.out.println("Aafrin");
            break;
            case 102: System.out.println("Ashmin");
            break;
            case 103: System.out.println("Sadhna");
            break;
            
            default: System.out.println("Not valid roll no.");
            break;
            
        }
        obj.close();
    }
}