package array;

import java.util.*;

public class LongestSubstring {

    public static void main(String[] args) {
        String s = "pqpqsrs";
        int k=3;
        Set<Character> st = new HashSet<>();
        int ans=0;
        for (int i = 0; i < s.length(); i++) {
            st.clear();
            for (int j = i; j < s.length(); j++) {
                st.add(s.charAt(j));
                if (st.size() == k) {
                    ans = Math.max(ans, j - i + 1);
                }
                if (st.size() > k)
                    break;
            }
        }
        System.out.println("Length of longest substring with " + k + " unique characters is: " + ans);
        Map<Character, Integer> charIndexMap = new HashMap<>();
        int left = 0;
        int maxLength = 0;
        for (int right = 0; right < s.length(); right++) {
            char currentChar = s.charAt(right);
            charIndexMap.put(currentChar, charIndexMap.getOrDefault(currentChar, 0) + 1);
            while (charIndexMap.size() > k) {
                char leftChar = s.charAt(left);
                charIndexMap.put(leftChar, charIndexMap.get(leftChar) - 1);
                if (charIndexMap.get(leftChar) == 0) {
                    charIndexMap.remove(leftChar);
                }
                left++;
            }
            if (charIndexMap.size() == k) {
                maxLength = Math.max(maxLength, right - left + 1);
            }
        }
        System.out.println("Length of longest substring with " + k + " unique characters is: " + maxLength);
    }
}
