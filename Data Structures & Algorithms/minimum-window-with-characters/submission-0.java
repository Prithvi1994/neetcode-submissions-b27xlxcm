class Solution {
    public String minWindow(String s, String t) {
        Map<Character, Integer> map = new HashMap<>();
        // map for t
        for(char c: t.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0)+1);
        }
        // check in s for presence of t map
        int l=0, r=0, n=s.length();
        String res = "";
        int minLen = Integer.MAX_VALUE;
        int shoppingList = map.size();

        while(r<n) {
            char cur = s.charAt(r++);
            if(map.containsKey(cur)) {
                map.put(cur, map.get(cur)-1);
                if(map.get(cur) == 0) // if all occurances of cur is consumed, check off the item in list
                    shoppingList--;
            }
            
            while(shoppingList == 0) {
                // move left ptr towards right --> shrink the window
                // minLen = Math.min(minLen, r-l);
                if(r-l <= minLen) {
                    minLen = r-l;
                    res = s.substring(l, r);
                }

                char left = s.charAt(l++);
                if(map.containsKey(left)) {
                    map.put(left, map.get(left)+1);
                    if(map.get(left) > 0) 
                        shoppingList++;
                }
            }

        }
        return res;
    }
}
