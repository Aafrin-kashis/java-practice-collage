class Test {
    int a,b;

    Test (int x,int y) {
     a=x;
     b=y;
    }

    void add () {
        int s;
        s=a+b;
        System.out.println("Sum is : "+s);
    }
}

class P17 {
    public static void main(String[] args) {
        Test obj= new Test (3,5);
        obj.add();
    }
}