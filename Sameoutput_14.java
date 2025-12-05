public class Sameoutput_14{
    public static void main(String args[]){
        String str="banana";
        String res="";
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            res+=ch;
        }
        System.out.println(res);
    }
}