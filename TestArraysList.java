import java.util.*;
public class TestArraysList {
    public static void main(String[] args) {
        int[] a = new int[10] ;
        int no = 0 ;
        int sum;
        Scanner cin = new Scanner(System.in) ;
        while (true) {
            if (no==a.length) break ;
            System.out.print("Input data= ");
            sum = cin.nextInt();
            if (sum==-1) break;
            a[no] = sum;
            no++;
        }
        System.out.println(Arrays.toString(a)+", no="+no);
//        System.out.println(Arrays.toString(a)+", no="+no);
//        a[no] = 99 ; no++ ;
//        System.out.println(Arrays.toString(a)+", no="+no);
//        a[no] = 87 ; no++ ;
//        System.out.println(Arrays.toString(a)+", no="+no);
//        a[no] = 66 ; no++ ;
//        System.out.println(Arrays.toString(a)+", no="+no);
    }
}
