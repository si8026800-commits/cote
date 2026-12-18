import java.util.*;

class Solution {
    public String[] solution(String[] picture, int k) {
        List<String> answerList = new ArrayList<>();

        for (String row : picture) {
            StringBuilder expandedRow = new StringBuilder();
            for (int i = 0; i < row.length(); i++) {
                char ch = row.charAt(i);
                for (int repeat = 0; repeat < k; repeat++) {
                    expandedRow.append(ch);
                }
            }

            String rowStr = expandedRow.toString();
            for (int repeat = 0; repeat < k; repeat++) {
                answerList.add(rowStr);
            }
        }

        return answerList.toArray(new String[0]);
    }
}