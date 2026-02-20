class Test1{
    int a,b;

    void getdata(int x, int y) {
        a=x;
        b=y;
    }

    void add(){
        System.out.println("Sum is: "+(a+b));
    }
}

class Test2{
    int a,b;

    void getnum(int x, int y){
        a=x;
        b=y;
    }

    void mult(){
        System.out.println("multiplication is: "+(a*b));
    }
}

class P15 {
    public static void main(String[] args) {
        Test1 obj1=new Test1();
        Test2 obj2=new Test2 ();
   
        obj1.getdata(2, 03);
        obj2.getnum(2, 06);
        
        obj1.add();
        obj2.mult();
    }
}