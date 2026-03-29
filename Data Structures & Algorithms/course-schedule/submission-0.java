class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        Map<Integer, List<Integer>> map = new HashMap<>();
        
        //build adjacency list - given a course, find the next ones we can take after it
        for(int[] pre : prerequisites) {
            int x = pre[1], y= pre[0];
            if(!map.containsKey(x)) {
                List<Integer> list = new ArrayList<>();
                list.add(y);
                map.put(x, list);
            } else {
                List<Integer> li = map.get(x);
                li.add(y);
                map.put(x, li);
            }
        }

        // for(int k: map.keySet()) {
        //     System.out.println(map.get(k));
        // }

        // Now that we have adj map, we can identify/pick any course, go to neighbors and mark them visited. 
        // Use a visited/set to track 

        int[] visited = new int[numCourses]; // 1 -> done, -1 -> visiting, 0- Not visited
        Arrays.fill(visited, 0);

        for(int i=0; i< numCourses; i++) {
            if(visited[i] == 0) {
                if(!dfs(visited, map, i)) { // canFinish
                    return false;
                }
            }
        }
        return true;

    }

    private boolean dfs(int[] visited,  Map<Integer, List<Integer>> map , int cur) {
        if(visited[cur] == 1)
            return true;
        if(visited[cur] == -1)
            return false;

        visited[cur] = -1;
        boolean res = true;
        // visit neighbors and perform dfs
        if(map.get(cur) != null) 
            for(int n : map.get(cur)) {
                res = res && dfs(visited, map, n);
            }
        visited[cur] = 1;
        return res;
    }


}
