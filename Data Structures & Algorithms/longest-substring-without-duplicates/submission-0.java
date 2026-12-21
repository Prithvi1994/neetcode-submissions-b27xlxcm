class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l=0,r=0,n=s.length();
        int res = 0;
        Map<Character, Integer> map = new HashMap<>();

        while(r<n) {
            char c = s.charAt(r++);
            map.put(c, map.getOrDefault(c, 0)+1);

            while(map.get(c) > 1) { //more than 1 count for current char, shrink from left to evict the previous occurance of it
                char lc = s.charAt(l++);
                map.put(lc, map.get(lc)-1);
                if(map.get(lc) == 0)
                    map.remove(lc);
            }

            res = Math.max(r-l, res);
        }
        return res;
    }
}
