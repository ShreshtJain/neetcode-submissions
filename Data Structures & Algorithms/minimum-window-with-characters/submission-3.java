class Solution {
    public String minWindow(String s, String t) {
        HashMap<Character,Integer> freq = new HashMap<Character,Integer>();

        for(char ch :t.toCharArray())
        {
            freq.put(ch,freq.getOrDefault(ch,0)+1);
        }

        int left = 0;
        int right = 0;
        int min = Integer.MAX_VALUE;
        int start = 0;
        int count = 0;

        while(right<s.length())
        {
                    if(freq.containsKey(s.charAt(right)))
                    {
                        if(freq.get(s.charAt(right)) > 0)
                        {
                            count++;
                        }

                        freq.put(s.charAt(right), freq.get(s.charAt(right)) - 1);
                    }

                    while(count == t.length())
                    {

                        if(right - left + 1 < min)
                        {
                            min = right - left + 1;
                            start = left;
                        }

                        char ch = s.charAt(left);

                        if(freq.containsKey(ch))
                        {
                            freq.put(ch, freq.get(ch) + 1);

                            if(freq.get(ch) > 0)
                                count--;
                        }
                            left++;
                    }
                    right++;
                }

        return min == Integer.MAX_VALUE
        ? ""
        : s.substring(start, start + min);
    }
}
