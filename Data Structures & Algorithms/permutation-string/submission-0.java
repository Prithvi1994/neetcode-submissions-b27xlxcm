class Solution {
    public boolean checkInclusion(String s1, String s2) {
        Map<Character, Integer> map = new HashMap<>();
        // map for s1
        for(char c: s1.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0)+1);
        }
        // check in s2 for presence of s1 map
        int l=0, r=0, n=s2.length();

        int shoppingList = map.size();

        while(r<n) {
            char cur = s2.charAt(r++);
            if(map.containsKey(cur)) {
                map.put(cur, map.get(cur)-1);
                if(map.get(cur) == 0) // if all occurances of cur is consumed, check off the item in list
                    shoppingList--;
            }
            
            while(shoppingList == 0) {
                if(r-l == s1.length())
                    return true;
                
                // move left ptr towards right --> shrink the window
                char left = s2.charAt(l);
                if(map.containsKey(left)) {
                    map.put(left, map.get(left)+1);
                    if(map.get(left) > 0) 
                        shoppingList++;
                }
                l++;
            }

        }
        return false;

    }
}
