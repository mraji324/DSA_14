public class String_remduplicates_14{
    public static void main(String args[]){
        String str="mmississippi";
        String res=" ";
        for(int i=0;i<str.length();i++){
             char ch = str.charAt(i);
            if(i==0||ch!=str.charAt(i-1)){
                res+=ch;
            }
        }
        System.out.println(res);
    }
}