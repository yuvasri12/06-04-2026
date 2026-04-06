public class Fibonacci {
    static  int n1=0, n2=1, n3=0;
    static void Fibonaci (int count){
        if (count > 0){
            n3 = n1 + n2;
            n1 = n2;
            n2 = n3;
            System.out.println(n3);
            Fibonaci(count-1);
        }
    }

    public static void main(String[] args) {
        System.out.println(n1 + n2 );
        Fibonaci( 10);
    }
}
