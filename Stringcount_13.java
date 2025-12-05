
import java.util.LinkedHashMap;

public class Stringcount_13{
    public static void main(String[] args) {
        String str="mississippi";
        LinkedHashMap<Character,Integer> map=new LinkedHashMap<>();
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        System.out.println(map);
    }
}