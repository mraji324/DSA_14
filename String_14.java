public class String_14{
    public static void main(String[] args) {
        String str="abcdacbabcdcababc";
        String target="abc";
        int m=target.length();
        int n=str.length();
        for(int i=0;i<n-m;i++){
            int j=0;
            while(j<m && str.charAt(i+j)==target.charAt(j)){
                j++;
            }
            if(j==m){
                System.out.println("the index of:"+i);
            }
        }
    }

}
