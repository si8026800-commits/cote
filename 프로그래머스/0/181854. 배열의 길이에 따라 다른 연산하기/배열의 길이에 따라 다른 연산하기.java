class Solution {
    public int[] solution(int[] arr, int n) {
        int[] answer = arr.clone();
        int startIdx = (arr.length % 2 == 0) ? 1 : 0;

        for (int i = startIdx; i < answer.length; i += 2) {
            answer[i] += n;
        }

        return answer;
    }
}