class TimeMap {
    private Map<String, ArrayList<Integer>> mapKeyToTs;
    private Map<Integer, String> mapTsToVal;
    private static final String EMPTY = "";

    public TimeMap() {
        mapKeyToTs = new HashMap<>();
        mapTsToVal = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        mapKeyToTs.putIfAbsent(key, new ArrayList<>());
        ArrayList<Integer> tsList = mapKeyToTs.get(key);
        int first = findFirstOrPrev(tsList, timestamp);
        int index = Math.min(first + 1, tsList.size());
        
        tsList.add(index, timestamp);
        mapTsToVal.put(timestamp, value);
    }
    
    public String get(String key, int timestamp) {
        ArrayList<Integer> tsList = mapKeyToTs.get(key);
        if (tsList == null) {
            return EMPTY;
        }
        int n = tsList.size();
        int first = findFirstOrPrev(tsList, timestamp);
        if (first == -1 || first == n) {
            return EMPTY;
        }
        int target = tsList.get(first);
        return mapTsToVal.getOrDefault(target, EMPTY);
    }

    private int findFirstOrPrev(ArrayList<Integer> tsList, int timestamp) {
        int n = tsList.size();
        int l = 0, r = n;
        while (l < r) {
            int m = l + (r - l) / 2;
            if (timestamp <= tsList.get(m)) {
                r = m;
            } else {
                l = m + 1;
            }
        }

        if (l > n) {
            return n;
        }
        return l < n && tsList.get(l) == timestamp ? l : l - 1;
    }
}
