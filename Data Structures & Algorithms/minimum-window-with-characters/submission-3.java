class Solution {
    public String minWindow(String s, String t) {
        if(t.length() > s.length()) return "";
        
        Map<Character, Integer> map = new HashMap<>();
        int num = 0;
        int l = 0, r = 0;
        String ans = "";
        int shortest = Integer.MAX_VALUE;

        for(char c : t.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) - 1);
        }
        int size = map.size();

        while(r < s.length()) {
            while(num < size && r < s.length()) {
                char c = s.charAt(r);
                if(map.containsKey(c)) {
                    map.put(c, map.get(c) + 1);
                    if(map.get(c) == 0) {
                        num++;
                    }
                }
                r++;
            }

            if(num == size) {
                while(!map.containsKey(s.charAt(l)) || map.get(s.charAt(l)) >= 0) {
                    char c = s.charAt(l);
                    if(map.containsKey(c)) {
                        if(map.get(c) == 0) {
                            if(r - l < shortest) {
                                shortest = r - l;
                                ans = s.substring(l, r);
                            }
                            num--;
                            map.put(c, map.get(c) - 1);
                            l++;
                            break;
                        }
                        map.put(c, map.get(c) - 1);
                    }
                    l++;
                }
            }
        }

        return ans;
    }
}
