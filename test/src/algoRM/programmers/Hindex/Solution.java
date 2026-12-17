package algoRM.programmers.Hindex;

import java.util.Arrays;

public class Solution {

    // 최댓값 구하기
    static int getAnswer(int[] citations, int highest) {

        int max = 0;

        for (int i = 0; i <= highest; i++) {
            // i보다 큰 것의 갯수를 세고
            int count = 0;
            for (int j = citations.length - 1; j >= 0 ; j--) {
                if (citations[j] >= i) {
                    count++;
                }else break;
            }

            // 갯수가 i보다 크거나 같으면 max 갱신 후 다음
            if (count >= i) {
                max = i;
            }else return max;   // 작으면 현재값으로 리턴


        }

        return max;

    }


    public int solution(int[] citations) {
        int answer = 0;

        // 알고리즘 구현

        // 정렬 후 최댓값 구하기
        Arrays.sort(citations);

        int highest = citations[citations.length - 1];


        return getAnswer(citations, highest);
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        // 테스트 케이스 1
        int[] citations1 = {3, 0, 6, 1, 5};
        System.out.println(sol.solution(citations1)); // 정답: 3

        // 테스트 케이스 2
        int[] citations2 = {4, 4, 4};
        System.out.println(sol.solution(citations2)); // 정답: 3

        // 테스트 케이스 3
        int[] citations3 = {0, 0, 0};
        System.out.println(sol.solution(citations3)); // 정답: 0

        // 테스트 케이스 4
        int[] citations4 = {10, 8, 5, 4, 3};
        System.out.println(sol.solution(citations4)); // 정답: 4

        // 테스트 케이스 5
        int[] citations5 = {10, 10, 10, 10, 10};
        System.out.println(sol.solution(citations5)); // 정답: 5
    }
}