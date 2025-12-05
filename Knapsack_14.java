import java.util.Arrays;
class Items{
    int weight,profit;
    double ratio;
    public Items(int weight,int profit){
        this.weight=weight;
        this.profit=profit;
        ratio=(double)profit/weight;
    }
}
    public class Knapsack_14{
    public static void main(String[] args) {
        Items[] Item={new Items(10,60),
        new Items(20,100),//store chesindhi objects normal data kadhu array lo
        new Items(30,120)};
        int capacity=50;
        double profit=0.0;
        Arrays.sort(Item,(a,b)->Double.compare(a.ratio, b.ratio));
        for(Items it:Item){
            if(capacity>=it.weight){
                profit=profit + it.profit;
                capacity=capacity - it.weight;
            }else{
                profit+= it.ratio * capacity;
                capacity=0;
            }
        }
        System.out.println("Maximum Profit = " + profit);
    }
}