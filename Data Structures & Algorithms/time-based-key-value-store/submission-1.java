class TimeMap {
    Map<String,List<ArrayList<String>>> map;
    
    public TimeMap() {
        this.map = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        if(!map.containsKey(key))
        {
            map.put(key,new ArrayList<ArrayList<String>>());
        }
            ArrayList<String> list = new ArrayList<String>();
            list.add(value);
            list.add(Integer.toString(timestamp));
            map.get(key).add(list);
    }
    
    public String get(String key, int timestamp) {
        List<ArrayList<String>> list = this.map.get(key);

        String value = "";

        if(list==null)
            return value;

        int left = 0;
        int right = list.size()-1;

        while(left<=right)
        {
            int mid = left+(right-left)/2;

            if(Integer.parseInt(list.get(mid).get(1))==timestamp)
            {
                return list.get(mid).get(0); 
            }
            else if(Integer.parseInt(list.get(mid).get(1))<timestamp)
            {
                value = list.get(mid).get(0);
                left=mid+1;
            }
            else
            {
                right=mid-1;
            }
        }

        return value;
    }
}

/**
 * Your TimeMap object will be instantiated and called as such:
 * TimeMap obj = new TimeMap();
 * obj.set(key,value,timestamp);
 * String param_2 = obj.get(key,timestamp);
 */