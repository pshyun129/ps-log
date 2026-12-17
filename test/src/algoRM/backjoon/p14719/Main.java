package algoRM.backjoon.p14719;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static int H;   // 세로 높이 (필요 없을수도)
    static int W;   // 가로 길이
    static int[] arr;   // 배열
    static int max; // 가장 높은애
    static int answer;


    static void count() {
        int leftIdx;

        // 가장 높은 애부터 시작
        for (int i = max; i > 0; i--) {
            // 기준 인덱스 초기화
            leftIdx = -1;

            for (int j = 0; j < W; j++) {
                // 현재 인덱스의 높이가 i 보다 크거나 같으면
                if (arr[j] >= i) {
                    if (leftIdx == -1) {
                        leftIdx = j;
                        continue;
                    } else {
                        // 기준 인덱스가 있는 경우
                        answer += j - leftIdx - 1;
                        leftIdx = j;
                    }
                }
            }

        }

    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        st = new StringTokenizer(br.readLine());

        H = Integer.parseInt(st.nextToken());
        W = Integer.parseInt(st.nextToken());

        arr = new int[W];

        st = new StringTokenizer(br.readLine());

        max = 0;

        // 배열 만들기
        for (int i = 0; i < W; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
            max = Math.max(max, arr[i]);
        }

        answer = 0;

        count();

        System.out.print(answer);





    }
}
