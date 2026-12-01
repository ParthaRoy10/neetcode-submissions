class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        

        List<List<Integer>> graph= new ArrayList<>();

        for(int i=0;i<numCourses;i++){
            graph.add(new ArrayList<>());
        }

        for(int[] entry:prerequisites){
            int u=entry[0];
            int v=entry[1];

            graph.get(u).add(v);
        }

        int[] state = new int[numCourses];
        List<Integer> ans = new ArrayList<>();
    

        for(int i=0;i<numCourses;i++){
            if(state[i] == 0){
                if(hasCycle(graph,state,ans,i)){
                    return new int[0];
                }
            }
        }
        int[] res = new int[numCourses];

        for(int i=0;i<numCourses;i++){
            res[i] = ans.get(i);
        }

        return res;
    }


    private static boolean hasCycle(
        List<List<Integer>> graph,
        int[] state,
        List<Integer> ans,
        int i
    ){  
        if(state[i] == 1){
            return true;
        }

        if(state[i] == 2){
            return false;
        }

        
        state[i] = 1;

        for(int nei:graph.get(i)){
            if(hasCycle(graph,state,ans,nei)){
                return true;
            }
        }
        state[i] = 2;
        ans.add(i);
        return false;
    }
}
