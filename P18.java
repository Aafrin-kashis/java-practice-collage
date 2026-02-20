class Test {
    int a,b;

    void calc(int x) {
        a=x;
        int s;
        s=a*a;
        System.out.println("Square is: "+s);
    }

    void calc (int x,int y) {
        a=x;
        b=y;
        System.out.println("Area is: "+(a*b));
    }
}

class P18 {
    public static void main(String[] args) {
        Test obj =new Test ();
        obj.calc(4);
        obj.calc(3,4);
    }
}