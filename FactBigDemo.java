
import java.math.BigInteger;
public class FactBigDemo {
    public static void main(String[] args) {
        // 5! = 1*2*3*4*5 0r 5*4*3*2*1
        //       2*3*4*5

        int n = 20;
        BigInteger fact = BigInteger.ONE;

        for (int i = 2; i < n ; i++) { //5<=5
            {
                fact = fact.multiply(BigInteger.valueOf(i)
                );
                //1*2
            }
            System.out.println(fact);
        }
    }

}
