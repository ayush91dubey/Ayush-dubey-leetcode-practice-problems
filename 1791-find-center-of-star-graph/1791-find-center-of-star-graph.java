class Solution {
    public int findCenter(int[][] edges) {
        int n=edges.length+1;
        int[] arr= new int[n+1];
        for(int i=0;i<edges.length;i++){  //using two for loops 
            int u=edges[i][0];
            int v=edges[i][1];

            arr[u]++;
            arr[v]++;
        }
        for(int i=0;i<=n;i++){
            if(arr[i]==n-1)
            return i;
        }
        return -1;
        // time complexity is O(N)
        
    }
}