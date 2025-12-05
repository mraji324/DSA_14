public class Atm_14{
    public static void main(String[] args) {
        int[] arr={500,200,100,50,10};
        int target=25760;
        for(int note:arr){
            int count=target/note;
            if(count>0){
                System.out.println(note+"x"+count);
                target-=count*note;
            }
        }
    }
}