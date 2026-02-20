class Test {
    int a,b;

    void Calc(int x) {
        a=x;
        System.out.println("Square is: "+(a*a));
    }

    void Calc(int x, int y) {
        a=x;
        b=y;
        System.out.println("Area of rectangle is: "+(a*b));
    }
}

class P18 {
    public static void main(String[] args) {
        Test obj=new Test ();
        obj.Calc(3);
        obj.Calc(4, 5);
    }
}