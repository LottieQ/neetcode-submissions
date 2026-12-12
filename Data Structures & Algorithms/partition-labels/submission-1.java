class Solution {
    public List<Integer> partitionLabels(String s) {
        int[] count = new int[26];
        List<Integer> ans = new ArrayList<>();
        int end = 0 , prev = -1;

        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);
            count[c - 'a'] = i;
        }

        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);

            end = Math.max(end, count[c - 'a']);
            if(i == end) {
                ans.add(i - prev);
                prev = end;
            }
        }

        return ans;
    }
}
