class room {
    int a,b;

    room(int x, int y) {
        a=x;
        b=y;
    }

    void Square () {
        int S;
        S=a*a;
        System.out.println("Area of Square is "+S);
    }

    void Peri () {
        int P;
        P=2*(a+b);
        System.out.println("Perimeter of Square is: "+P);
    }
}

class P17 {
    public static void main(String[] args) {
        room obj=new room(3, 05);
        obj.Square();
        obj.Peri();
    }
}