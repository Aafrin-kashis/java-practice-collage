class Test {
    int a,b;

    void getdata (int x, int y) {
        a=x;
        b=y;
    }

    void add () {
        System.out.println("Sum is: "+(a+b));
    }
}

class Test2 {
    int a,b;

    void getnum ( int x, int y) {
        a=x;
        b=y;
    }

    void mult () {
        System.out.println("Multi is: "+(a*b));
    }
}

class P15 {
    public static void main(String[] args) {
        Test obj1 = new Test ();
        Test2 obj2 = new Test2();

        obj1.getdata (3,4);
        obj2.getnum (2,8);

        obj1.add();
        obj2.mult();
    }
}