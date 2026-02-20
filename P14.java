class Test{
    int a,b;

    void getdata (int x, int y) {
        a=x;
        b=y;
    }

    void add() {
        System.out.println("Sum is: "+(a+b));
    }

    void mult () {
        System.out.println("Multiplication is: "+(a*b));
    }
}

class P14 {
    public static void main(String[] args) {
        Test obj= new Test ();
        obj.getdata(3, 4);
        obj.add();
        obj.mult();
    }
}