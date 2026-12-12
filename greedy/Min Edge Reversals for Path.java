//https://www.geeksforgeeks.org/problems/minimum-edges/1
//using 0-1 BFS is a briliant idea
import java.util.*;
class Solution {
    public int minimumEdgeReversal(int[][] edges, int n, int src, int dst) {
        //create a modified adj lst which stores the adges along with the cost
        //u->v (og direction cost 0) but reverse it v->u (reverse costs 1)
        //lets use 0-1 BFS using a dequeue to traverse in og and reversed conditions
        //it helps us in traversing cheaper paths first 
        //and the reversed paths are naturally traversed once the un reversed paths are checked
        
        //okay first step is to create our mod adj using edges,n they given
        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();
        for(int i = 0; i <= n; i++) { // 1 based indexing
            adj.add(new ArrayList<>());
        }
        for(int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            adj.get(u).add(new int[]{v, 0});
            adj.get(v).add(new int[]{u, 1}); //our reverse curse teachnique
        }
        
        //lets use an array to store the distances
        int[] dist = new int[n + 1]; // 1 based indexing
        Arrays.fill(dist, Integer.MAX_VALUE);
        Deque<Integer> dq = new ArrayDeque<>();
        dist[src] = 0;//dist[i] represents the minimum number of reversals required to reach vertex i
        dq.offerFirst(src); 
        
        //processing the dq
        while(!dq.isEmpty()) {
            int node = dq.pollFirst();
            for(int[] edge : adj.get(node)) {
                int next = edge[0];
                int cost = edge[1];
                //if we discover a cheaper route to an already discovered vertex
                if(dist[node] + cost < dist[next]) {
                    dist[next] = dist[node] + cost;
                    if(cost == 0) { //add cheaper routes to the front of the queue
                        dq.offerFirst(next);
                    }
                    else { //add routes which need reversal to the end ,behind the cheaper ones
                        //these gets executed only if a direct path is not possible
                        dq.offerLast(next);
                    }
                }
            }
        }
        //this is so smooth using dq and all
        return dist[dst] == Integer.MAX_VALUE ? -1 : dist[dst];
    }
}
/*
fk this idea,using dequeue to explore cheaper side is the best 
think for this eg using the below idea and you will know where u fked up
Edges:
1 → 2
2 → 3
4 → 3
4 → 5

Source = 1
Destination = 5

my idea is traverse from source and the destination vertex
-if get to reach the destination only via the source then return 0,cause no need to reverse any edges
-if i cannot reach the des from src then i will bfs from des and try to reach any of the vertexes traversed by bfs
-to accomplish this i have to keep the distance noted for every vertex in a hashmap ig
class Solution {
    public int minimumEdgeReversal(int[][] edges, int n, int src, int dst) {
        //lets use a hashmap to store the edges so we can access them
        //there can be more than 1 edge for a vertex so lets use a list
        Map<Integer,ArrayList<Integer>> hm=new HashMap<>();
        //lets build our hm who is on edge ,hehe ;)
        for(int i=0;i<edges.length;i++){
            int v=edges[i][0];
            int e=edges[i][1];
            if(hm.containsKey(v)){
                ArrayList<Integer> lst=hm.get(v);
                lst.add(e);
                hm.put(v,lst);
            }
            else{
                ArrayList<Integer> lst=new ArrayList<>();
                lst.add(e);
                hm.put(v,lst);
            }
        }
        //hashmap to note the vertex and the travel cost
        Map<Integer,Integer> cost=new HashMap<>();
        //okay lets implement bfs from src
        Queue<Integer> sq=new LinkedList<>();
        sq.offer(src);
        int dis=0;
        while(!sq.isEmpty()){
            int size=sq.size();
            dis++;
            for(int i=0;i<size;i++){
                int v=sq.poll();
                if(v==dst){  //no need to reverse any edge
                    return 0;
                }
                ArrayList<Integer> lst = hm.getOrDefault(v, new ArrayList<>()); //no need to think about visited and backtracking ,cause bfs traverses in the same level
                for(int ele:lst){
                    sq.offer(ele);
                    //note the distance
                    if(cost.containsKey(ele)){
                        cost.put(ele,Math.min(cost.get(ele),dis));
                    }
                    else{
                        cost.put(ele,dis);
                    }
                }
            }
        }
        //okay we are there means we gotta reverse some edges to reach our destination
        Queue<Integer> dq=new LinkedList<>();
        dq.offer(dst);
        dis=0;
        while(!dq.isEmpty()){
            int size=dq.size();
            dis++;
            for(int i=0;i<size;i++){
                int v=dq.poll();
                //lets chek if this path is visited from the src
                if(cost.containsKey(v)){
                    //return the minimum of the distance from src or dst
                    return Math.min(cost.get(v),dis);
                    //you can either change the edges from the src or dst side 
                }
                ArrayList<Integer> lst = hm.getOrDefault(v, new ArrayList<>());
                for(int ele:lst){
                    dq.offer(ele);
                }
            }
        }
        return -1;
    }
}
*/