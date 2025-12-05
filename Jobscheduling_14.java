public class obscheduling_14{
    public static void main(String args[]){
        int[] start={1,3,6,5,2};
        int[] end={3,4,8,7,5};
        int n=start.length;
        int lastEnd=end[0];
        System.out.println("Activity 0->("+start[0]+","+end[0]+")");
        for(int i=1;i<n;i++){
            if(start[i]>=lastEnd){
                System.out.println("Activity "+i+"->("+start[i]+","+end[0]+")");
                lastEnd=end[i];
            }
        }
    }
}