class Solution {
    public int solution(int[] rank, boolean[] attendance) {
        int n = rank.length;
        int[] studentByRank = new int[n + 1];

        for (int i = 0; i < n; i++) {
            studentByRank[rank[i]] = i;
        }

        int[] selected = new int[3];
        int count = 0;

        for (int r = 1; r <= n && count < 3; r++) {
            int studentIdx = studentByRank[r];
            if (attendance[studentIdx]) {
                selected[count++] = studentIdx;
            }
        }

        return 10000 * selected[0] + 100 * selected[1] + selected[2];
    }
}