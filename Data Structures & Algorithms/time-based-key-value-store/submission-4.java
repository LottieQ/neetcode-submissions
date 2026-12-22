class TimeMap {
    Map<String, List<Pair>> map;

    public TimeMap() {
        map = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        Pair curr = new Pair(value, timestamp);
        map.computeIfAbsent(key, k -> new ArrayList<>()).add(curr);
    }
    
    public String get(String key, int timestamp) {
        if(!map.containsKey(key) || map.get(key).getFirst().getTime() > timestamp) {
            return "";
        }
        List<Pair> list = map.get(key);
        int l = 0, r = list.size() - 1;
        
        while(l <= r) {
            int mid = l + (r - l) / 2;
            Pair curr = list.get(mid);
        
            if(curr.getTime() == timestamp) {
                return curr.getValue(); 
            }else if(curr.getTime() > timestamp) {
                r = mid - 1;
            }else {
                l = mid + 1;
            }
        }

        return r >= 0 ? list.get(r).getValue() : "";
    }

    private class Pair {
        private String value;
        private int time;
        
        public Pair(String value, int time) {
            this.value = value;
            this.time = time;
        }

        public int getTime() {
            return time;
        }

        public String getValue() {
            return value;
        }
    }
}
