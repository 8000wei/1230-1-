
public class TestConditional {
    public static void main(String[] args) {
        int score = 75 ;
        int flag ;
        flag = ((score>=60)?1:0) ; // conditional operator ?:
        System.out.println("flag="+flag);
//        if (score>=60) {
//            flag = 1;
//        }else {
//            flag = 0;
//        }
        int new_score = (score>=60)?(score+5):59 ;
        System.out.println("new score"+new_score);
    }
}
