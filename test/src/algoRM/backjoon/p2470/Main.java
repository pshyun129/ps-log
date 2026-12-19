package algoRM.backjoon.p2470;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    static int N;   //전체 용액의 수
    static int[] arr;   // 용액 배열
    static int minSum;  // 최소인 합
    static int x;   // 합이 최소일 때의 값1
    static int y;   // 합이 최소일 때의 값2


    static void getMin() {
        int pl = 0;     // 왼쪽 포인터
        int pr = N - 1; // 오른쪽 포인터
        minSum = Integer.MAX_VALUE;

        while (pl < pr) {
            int a = arr[pl];
            int b = arr[pr];

            // 만약 2개의 합이 0이면 종료
            if (a + b == 0) {
                x = a;
                y = b;
                return;
            }

            // 만약 합의 절댓값이 minsum보다 작으면 갱신
            if (Math.abs(a + b) < minSum) {
                minSum = Math.abs(a + b);
                x = a;
                y = b;
            }

            // 합이 양수이면 오른쪽 포인터 이동
            if (a + b > 0) {
                pr--;
            } else pl++;

//            System.out.println("minsum : " + minSum + ", x : " + x + ", y : " + y);

        }
    }


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        N = Integer.parseInt(br.readLine());

        st = new StringTokenizer(br.readLine());

        arr = new int[N];

        for (int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        Arrays.sort(arr);

        getMin();

        System.out.print(x + " " + y);


    }
}
