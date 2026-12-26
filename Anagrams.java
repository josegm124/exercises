import java.util.*;
import java.util.stream.*;

/*
 * EXERCISE 3: Group Anagrams
 *
 * Instructions:
 * Implement groupAnagrams. It groups the words that are anagrams of each
 * other (same letters, same number of times, any order).
 *
 * - Ignore letter case, but keep the original words in the result.
 * - A null list returns an empty list.
 * - The order of the groups does not matter.
 *
 * Example 1:
 *   Input:  ["eat", "tea", "tan", "ate", "nat", "bat"]
 *   Output: [[eat, tea, ate], [tan, nat], [bat]]
 *
 * Example 2:
 *   Input:  ["Roma", "amor", "Java"]
 *   Output: [[Roma, amor], [Java]]
 */
public class Anagrams {

    public static List<List<String>> groupAnagrams(List<String> words) {
        if (words == null) {
            return List.of();
        }
        Map<String, List<String>> result = new HashMap<>();
        
        for (String s : words) {
            String cleaWord = sortLetters(s);
            if (result.containsKey(cleaWord)) {
                result.get(cleaWord).add(s);
            } else {
                List<String> group = new ArrayList<>();
                group.add(s);
                result.put(cleaWord, group);
            }
        }
        return new ArrayList<>(result.values());
    }

    private static String sortLetters(String word) {
        char[] myKey = word.toLowerCase().toCharArray();
        Arrays.sort(myKey);
        return new String(myKey);
    }

    public static void main(String[] args) {
        System.out.println(groupAnagrams(List.of("eat", "tea", "tan", "ate", "nat", "bat")));
        System.out.println(groupAnagrams(List.of("Roma", "amor", "Java")));
    }
}