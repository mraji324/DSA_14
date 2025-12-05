import java.util.Arrays;
public class Greedy_14{
    public static void main(String[] args) {
        int[] arr={3,10,6,2,1};
        int target=10;
        Arrays.sort(arr);
        int count=0,sum=0;
        System.out.print("Numbers picked:");
        for(int num : arr){
            if(sum + num<=target){
                sum+=num;
                count++;
                System.out.print(num + " ");
            }
        }
        System.out.println();
        System.out.println("Maximum numbers combination are:"+count);
        System.out.println("Total sum = " + sum);
    }
}