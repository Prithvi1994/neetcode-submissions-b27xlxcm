class Solution {
    public int characterReplacement(String s, int k) {
        int l=0,r=0,n=s.length();
        int res = 0;
        Map<Character, Integer> map = new HashMap<>();
        int maxCharCount = 0;

        while(r<n) {
            char c = s.charAt(r++);
            map.put(c, map.getOrDefault(c, 0)+1);
            maxCharCount = Math.max(maxCharCount, map.get(c));

            while((r-l) - (maxCharCount+k) > 0) { //more chars than (maxCharCount+k), scope to remove chars from left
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
