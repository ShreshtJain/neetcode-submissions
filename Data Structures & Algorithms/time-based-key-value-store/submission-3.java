class TimeMap {
    Map<String,List<Value>> map;
    
    public TimeMap() {
        this.map = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        if(!map.containsKey(key))
        {
            map.put(key,new ArrayList<Value>());
        }
            Value v = new Value(value,timestamp);
            map.get(key).add(v);
    }
    
    public String get(String key, int timestamp) {
        List<Value> list = this.map.get(key);

        if(list==null)
            return "";

        String value = "";

        int left = 0;
        int right = list.size()-1;

        while(left<=right)
        {
            int mid = left+(right-left)/2;

            if(list.get(mid).timestamp==timestamp)
            {
                return list.get(mid).value; 
            }
            else if(list.get(mid).timestamp<timestamp)
            {
                value = list.get(mid).value;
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

class Value
{
    String value;
    int timestamp;

    Value(String value, int timestamp)
    {
        this.value=value;
        this.timestamp=timestamp;
    }
}

/**
 * Your TimeMap object will be instantiated and called as such:
 * TimeMap obj = new TimeMap();
 * obj.set(key,value,timestamp);
 * String param_2 = obj.get(key,timestamp);
 */