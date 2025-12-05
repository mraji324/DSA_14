import java.util.Scanner;
import java.util.Arrays;
public class Greedy1_14{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of items picked:");
        int size=sc.nextInt();
        int[] arr=new int[size];
        for(int i=0;i<size;i++){
            System.out.println(arr[i]+" ");
            System.out.println("Enter amount:");
            int num=sc.nextInt();
        }
        Arrays.sort(arr);
        int count=0;
        int sum=0;
        for(int num:arr){
            sum=sum+arr[i];
            if(sum<=num){
                count++;
            }
        }
    }
}