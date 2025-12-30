
public class TestIncDec {
    public static void main(String[] args) {
        int a=5 ,b=3;
        a=b ;
        System.out.println("a="+a);
        System.out.println("a=b -> "+(a=b));
        b = (a = 7) ;
        System.out.println("a="+a+" , b="+b);
        
        int c,d;
        a=b=c=d=-1;
        // a=(b=(c=(d=-1)))
        // y = a+b+c; -> y=((a+b)+c)
        System.out.printf("%d %d %d %d\n",a,b,c,d);
}
private static void test3() {
        int i=5, j;
        //j = (++i)+i+5; // 6 6 5
        j = i+++i+5; // 5 6 5
        System.out.println("i="+i+", j="+j);
    }
    private static void test2() {
        int x=5, y=10 ;
        System.out.println("x="+x+", y="+y);
        // x=x+1; // x++; ++x;
        // ++x -> 先把x+1, 再取用x的值
        // x++ -> 先取用x的值, 再把x=x+1
        // int z = (++x)*y ; // x:5 -> 6 6*10=60
        //int z = (x++)*y; // 5*10=50, x: 5 -> 6
        int z = x++*--y ; // x:5, y:10 -> 9 5*9  = 45
        System.out.println("x="+x+", y="+y);
        System.out.println("x="+x+", y="+y);
    }
}
