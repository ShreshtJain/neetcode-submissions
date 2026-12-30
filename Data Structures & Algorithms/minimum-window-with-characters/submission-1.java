class Solution {
    public String minWindow(String s, String t) {
        HashMap<Character,Integer> freq = new HashMap<Character,Integer>();

        for(char ch :t.toCharArray())
        {
            freq.put(ch,freq.getOrDefault(ch,0)+1);
        }

        int left = 0;
        int right = 0;
        StringBuilder output = new StringBuilder("");
        StringBuilder min = new StringBuilder("");
        int count = 0;

        while(right<s.length())
                {
                    output.append(s.charAt(right));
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
                        if(min.length()==0||right-left+1<min.length())
                        {
                            min = new StringBuilder(output);
                        }

                        char ch = s.charAt(left);

                        if(freq.containsKey(ch))
                        {
                            freq.put(ch, freq.get(ch) + 1);

                            if(freq.get(ch) > 0)
                                count--;
                        }
                            output.deleteCharAt(0);
                            left++;
                    }
                    right++;
                }
                
        return min.toString();
    }
}
