//https://www.spoj.com/problems/CHOCOLA/
//one advise:perform the expensive cuts first
import java.util.*;
public class rough {
    public static void main(String[] args) {
        Scanner sn=new Scanner(System.in);
        int tests=sn.nextInt(); //test cases
        for(int i=0;i<tests;i++){
            int vc=sn.nextInt(); //vertical cut
            int hc=sn.nextInt(); //horizontal cut
            int[] v=new int[vc-1]; //cost for vertical cuts
            int[] h=new int[hc-1]; //cost for horizontal cuts
            for(int j=0;j<vc-1;j++){
                v[j]=sn.nextInt();
            }
            for(int j=0;j<hc-1;j++){
                h[j]=sn.nextInt();
            }
            System.out.println(find(h,v));
        }
    }
    public static int find(int[] v,int[] h){
        int cost=0;
        Arrays.sort(v);
        Arrays.sort(h);
        //we need to cut the either horizontally or vertically with highest costs first
        //since we are sorted in asc ,lets come from the back
        int x=v.length-1; //for vertical cut pointer
        int y=h.length-1; //horizontal cut pointer
        int vp=1; //no of pieces vertically
        int hp=1; //no of pieces horizontally
        while(x!=-1 && y!=-1){ //if either of one cut direction is finished then no need to compare the costs between these two
            if(v[x]>=h[y]){
                //when we are cutting vertically the no of cuts depends on the no of horizontal pieces
                cost=cost+hp*v[x--];
                vp++;
            }
            else{
                cost=cost+vp*h[y--]; //horizontal cut
                hp++;
            }
        }
        //if there are some horizontal cuts left
        while(y!=-1){
            cost=cost+vp*h[y--]; //horizontal cut
            hp++;
        }
        //if there are some vertical cuts left
        while(x!=-1){
            cost=cost+hp*v[x--]; //vertical cut
            vp++;
        }
        return cost;
    }
}
