class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length() > s2.length())
            return false;
        
        Map<Character, Integer> map = new HashMap<>();
        for(char c : s1.toCharArray()) {
            map.putIfAbsent(c, 0);
            map.put(c, map.get(c)+1);
        }
        int QUOTA = map.size(); //s1 quota to be found in s2

        int l=0, r=0, n=s2.length();

        while(r<n) {
            char rc = s2.charAt(r++);
            if(map.containsKey(rc)) {
                map.put(rc, map.get(rc)-1); // reduce , as we consumed
                if(map.get(rc) == 0)  // consumed all occurnaces of rc's s2 from s1
                    QUOTA--;
            }

            while(QUOTA == 0) {
                if(r-l == s1.length())
                    return true;
                char lc = s2.charAt(l++);
                if(map.containsKey(lc)) {
                    map.put(lc, map.get(lc)+1); // incr , as we are leaving lc behind the window
                    if(map.get(lc) > 0)  // add to quota as we need to cinsumer from right in future
                        QUOTA++;
                }
            }
        }
        return false;
    }
}
