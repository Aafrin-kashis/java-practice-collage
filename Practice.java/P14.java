class Test{
    int a,b;

    void getdata(int x,int y){
        a=x;
        b=y;
    }

    void add() {
        int sum;
        sum=a+b;
        System.out.println("Sum is: "+sum);
    }

    void mult(){
        int mult;
        mult=a*b;
        System.out.println("Multiplication is: "+mult);
    }
}

class P14{
    public static void main(String[] args) {
        Test obj= new Test ();
        obj.getdata(5, 6);
        obj.add();
        obj.mult();
    }
}