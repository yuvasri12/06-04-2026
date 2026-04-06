import java.util.Arrays;
import java.util.Scanner;

public class Anagram {

    public static boolean CheckAnagram( String a,String b){
        char ch1  [] = a.toCharArray();
        Arrays.sort(ch1);
        a = String.valueOf(ch1);
        char ch2 [] = a.toCharArray();
        Arrays.sort(ch2);
        b = String.valueOf(ch2);

        if (a.equals(b))
            return true;
        return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter string: ");
        String   a = sc.next();
        String b  = sc.next();
        System.out.println(CheckAnagram(a,b));
    }
}
