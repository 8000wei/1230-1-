
import java.util.*;

public class P74_EX {

    public static void main(String[] args) {
        // ArrayList<Integer> pos = new ArraysList<>() ;
        var pos = new ArrayList<Integer>();
        pos.add(10);
        pos.add(20);
        pos.add(30);
        System.out.println("pos=" + pos);
    }

    private static void EX() {
        Scanner cin = new Scanner(System.in);
        int size = 10;
        int[] pos = new int[size];
        int[] neg = new int[size];
        int posno = 0, negno = 0;
        System.out.print("Input data: ");
        while (true) {
            int x = cin.nextInt();
            if (x == 0) {
                break;
            }
            if (x > 0) { // -> pos[]
                pos[posno++] = x;
            } else { // x<0 -> neg[]
                neg[negno] = x;
                negno++;
            }
            System.out.println("pos[]=" + Arrays.toString(pos) + ", posNo=" + posno);
            System.out.println("neg[]=" + Arrays.toString(neg) + ", negNo=" + negno);

            int posSum = 0, negSum = 0;
            for (int i = 0; i < posno; i++) {
                posSum += pos[i];
            }
            for (int i = 0; i < negno; i++) {
                negSum += neg[i];
            }
            System.out.printf("avg of pos[]=%.2f\n", posSum * 1.0 / posno);
            System.out.printf("avg of neg[]=%.2f\n", negSum * 1.0 / negno);
        }
    }
}
