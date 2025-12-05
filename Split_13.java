import java.util.*;
public class Split_13{
    public static void main(String[] args) {
        String str="Java JAVA Java Code code";
        str=str.toLowerCase();
        String[] words=str.split("\\s+");
        HashMap<String,Integer> map=new HashMap<>();
        for(String w:words){
            map.put(w,map.getOrDefault(w,0)+1);
        }
        for(String key :map.keySet()){
            System.out.println(key + "=" +map.get(key));
        }

    }
}