import java.util.*;

class Solution {
    public int[] solution(int[] arr, int[] delete_list) {
        List<Integer> list = new ArrayList<>();

        for (int num : arr) {
            boolean shouldDelete = false;
            for (int del : delete_list) {
                if (num == del) {
                    shouldDelete = true;
                    break;
                }
            }
            if (!shouldDelete) {
                list.add(num);
            }
        }

        int[] answer = new int[list.size()];
        for (int i = 0; i < list.size(); i++) {
            answer[i] = list.get(i);
        }
        return answer;
    }
}