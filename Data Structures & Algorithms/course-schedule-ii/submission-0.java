class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        Map<Integer, List<Integer>> map = new HashMap<>();
        Stack<Integer> stack = new Stack<>();
        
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

        // Now that we have adj map, we can identify/pick any course, go to neighbors and mark them visited. 
        // Use a visited/set to track 

        int[] visited = new int[numCourses]; // 1 -> done, -1 -> visiting, 0- Not visited
        Arrays.fill(visited, 0);

        for(int i=0; i< numCourses; i++) {
            if(visited[i] == 0) {
                if(!dfs(visited, map, i, stack)) { // canFinish
                    return new int[]{};
                }
            }
        }

        int[] res = new int[numCourses];
        int c =0;
        while(!stack.isEmpty()) {
            res[c++] = stack.pop();
        }

        return res;
    }

    private boolean dfs(int[] visited,  Map<Integer, List<Integer>> map , int cur, Stack<Integer> s) {
        if(visited[cur] == 1)
            return true;
        if(visited[cur] == -1)
            return false;

        visited[cur] = -1;
        boolean res = true;
        // visit neighbors and perform dfs
        if(map.get(cur) != null) 
            for(int n : map.get(cur)) {
                res = res && dfs(visited, map, n, s);
            }
        visited[cur] = 1;
        s.push(cur);
        return res;
    }
}
