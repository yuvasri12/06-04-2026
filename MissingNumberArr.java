public class MissingNumberArr {
    public static void main(String[] args){
        int a[] = {9,6,4,2,3,5,7,0,1};
        int n = a.length;

        int first = (n*(n+1))/2;
        System.out.println(first);
        int arraysum =0;
        for(int ele: a){
            arraysum = arraysum+ele;
        }
        System.out.println(first-arraysum);
    }
}
