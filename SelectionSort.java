import java.util.Arrays;

public class SelectionSort {
    public static void main(String[] args) {
        int a[] = {25,10,30,34,5};
        System.out.println(Arrays.toString(a));
        for (int i = 0;i<a.length-1;i++){
            // finding minimum element index
            // swap index element with minimum element
           int  min = i;
            for (int j =i+1;j<a.length;j++){
                if (a[j]<a[min]){
                    min =j;
                }
                System.out.println(Arrays.toString(a));
            }
            // swapping(a[i],a[min])-25,5
            int temp = a[i];
        }
    }
}
