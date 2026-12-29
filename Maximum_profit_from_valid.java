class Solution {
//     List<List<Integer>> list;
//      int[] indegree;
//      int[] score;
//      boolean[] visited;
// int ans =0;
//     public int maxProfit(int n, int[][] edges, int[] score) {
//        this.list = new ArrayList<>();
// this.score =score;
// this.visited = new boolean[n];
//         for(int i =0;i<n;i++){
//             list.add(new ArrayList<>());
//         }
//         this.indegree = new int[n];
//         for(int[] edge : edges){
//             int from = edge[0];
//             int to = edge[1];
//             indegree[to]++;
//             list.get(from).add(to);
//         }

        // PriorityQueue<int[]> queue = new PriorityQueue<>((a,b)->Integer.compare(a[1],b[1]));
        
        // for(int i =0;i<n;i++){
        //     if(indegree[i] == 0){
        //         queue.offer(new int[]{i , score[i]});
        //     }
        // }
        // int start =1;
        // int ans =0;
        // int total =0;
        // while(!queue.isEmpty()){
           
        //         int[] curr = queue.poll();
        //         int node = curr[0];
        //         int cost = curr[1];
        //         total++;
        //         ans += start * cost;

        //         for(int next : list.get(node)){
        //             indegree[next]--;

        //             if(indegree[next] == 0){
        //                 queue.offer(new int[]{next ,score[next]});
        //             }
        //         }
        //         start++;
             
        // }
    //      dfs(n , 1 , 0,0);

    //     return ans;
    // }
    // private void dfs(int n , int position , int profit , int total){
    //     if(total == n){
    //         ans = Math.max(ans , profit);
    //         return;
    //     }

    //     for(int node =0;node<n;node++){

    //         if(visited[node] || indegree[node]!= 0) continue;
    //         visited[node] = true;
    //         for(int next : list.get(node)){
    //             indegree[next]--;
    //         }
    //         int newProfit = profit + position * score[node];
            
    //         dfs(n , position+1 , newProfit , total+1);
            
    //         for (int next : list.get(node)) {
    //             indegree[next]++;
    //         }
    //         visited[node] = false;
    //     }
      int[] score ;
      int[] pre;
Integer[] dp;
int n;
     public int maxProfit(int n, int[][] edges, int[] score) {
      this.score = score;
      this.pre = new int[n];
this.n = n;
       for(int[] edge  : edges){
        int from = edge[0];
        int to = edge[1];

          pre[to] |= (1 << from);
       }
       int totalMasks = 1 << n;
       dp = new Integer[totalMasks];
       return dfs(0);
    }
    private int dfs(int mask){
        if(mask == (1 << n) - 1 ) return 0;

        if(dp[mask] != null) return dp[mask];

        int ans = 0;
        int position = Integer.bitCount(mask)+1;
        for(int node = 0;node<n;node++){

            if((mask & ( 1 << node)) != 0) continue;

            if((pre[node] & mask ) != pre[node]) continue;

            int newMask = mask | (1 << node);

            int profit = score[node] * position + dfs(newMask);

            ans = Math.max(ans , profit);
        }
        return dp[mask]  =ans;
    }

}