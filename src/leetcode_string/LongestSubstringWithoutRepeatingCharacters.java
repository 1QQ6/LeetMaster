package leetcode_string;

import java.util.HashMap;

/**
 * LongestSubstringWithoutRepeatingCharacters
 *
 * 输入: s = "abcabcbb"
 * 输出: 3
 * 解释: 因为无重复字符的最长子串是 "abc"，所以其长度为 3。
 *
 */
public class LongestSubstringWithoutRepeatingCharacters {
    public static void main(String[] args) {
        LongestSubstringWithoutRepeatingCharacters solver = new LongestSubstringWithoutRepeatingCharacters();

        // 示例1
        String input1 = "abcabcbb";
        int result1 = solver.lengthOfLongestSubstring(input1);
        System.out.println("输入: \"" + input1 + "\"，最长无重复子串长度: " + result1);

        // 示例2
        String input2 = "bbbbb";
        int result2 = solver.lengthOfLongestSubstring(input2);
        System.out.println("输入: \"" + input2 + "\"，最长无重复子串长度: " + result2);

        // 示例3
        String input3 = "pwwkew";
        int result3 = solver.lengthOfLongestSubstring(input3);
        System.out.println("输入: \"" + input3 + "\"，最长无重复子串长度: " + result3);
    }


    public int lengthOfLongestSubstring(String s) {
        char[] charArray = s.toCharArray();
        int max = 0;
        int slow = 0;
        int fast = 0;
        HashMap<Character,Integer> hashMap = new HashMap<>();
        for (; fast < charArray.length; fast++) {
            if (hashMap.containsKey(charArray[fast])){
                slow = Math.max(slow,hashMap.get(charArray[fast])+1);
            }
            hashMap.put(charArray[fast],fast);
            max = Math.max(max,fast-slow +1);
        }
        return max;
    }
}





























