class student {
    int a,b;

     student() {
        a=5;
        b=2;
    }

    void display () {
        System.out.println("Value of a is: "+a);
        System.out.println("Value of b is: "+b);
    }
}

class P16 {
    public static void main(String[] args) {
        student obj=new student();
        obj.display();
    }
}