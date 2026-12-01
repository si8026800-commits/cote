import java.util.HashMap;
import java.util.Map;

class Solution {
    public int solution(String[] strArr) {
        Map<Integer, Integer> map = new HashMap<>();
        int max = 0;
        
        for (String str : strArr) {
            int len = str.length();
            map.put(len, map.getOrDefault(len, 0) + 1);
            max = Math.max(max, map.get(len));
        }
        
        return max;
    }
}