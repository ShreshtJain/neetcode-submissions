class Solution {
    public String minWindow(String s, String t) {

        // Handle empty strings
        if(t.isEmpty() || s.isEmpty())
            return "";

        // Store the required frequency of each character in t
        HashMap<Character,Integer> freq = new HashMap<>();

        for(char ch : t.toCharArray())
        {
            freq.put(ch, freq.getOrDefault(ch, 0) + 1);
        }

        int left = 0;
        int right = 0;

        // Length of the smallest valid window found so far
        int min = Integer.MAX_VALUE;

        // Starting index of the smallest valid window
        int start = 0;

        // Number of required character occurrences matched so far
        // This counts duplicate characters separately
        int count = 0;

        while(right < s.length())
        {
            // Check whether the current character is required
            if(freq.containsKey(s.charAt(right)))
            {
                // If its frequency is positive, we still need this occurrence
                if(freq.get(s.charAt(right)) > 0)
                {
                    count++;
                }

                // Decrement frequency even if it becomes negative.
                // Negative frequency indicates excess occurrences in the window.
                freq.put(s.charAt(right), freq.get(s.charAt(right)) - 1);
            }

            // Once all required character occurrences are matched,
            // try shrinking the window to find the smallest valid substring
            while(count == t.length())
            {
                // Update the minimum window if the current one is smaller
                if(right - left + 1 < min)
                {
                    min = right - left + 1;
                    start = left;
                }

                // Character that we are removing from the left of the window
                char ch = s.charAt(left);

                if(freq.containsKey(ch))
                {
                    // Restore its frequency because it is leaving the window
                    freq.put(ch, freq.get(ch) + 1);

                    // If frequency becomes positive, the window is now
                    // missing a required occurrence of this character
                    if(freq.get(ch) > 0)
                        count--;
                }

                // Move the left boundary forward
                left++;
            }

            // Expand the window by moving the right boundary forward
            right++;
        }

        // Return the smallest valid substring, or empty string if none exists
        return min == Integer.MAX_VALUE
                ? ""
                : s.substring(start, start + min);
    }
}