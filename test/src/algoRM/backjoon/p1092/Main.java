package algoRM.backjoon.p1092;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    static int N;   // 크레인 개수
    static int M;   // 상자의 개수
    static int[] craneArr;    // 크레인 배열
    static int[] boxArr;      // 상자 배열

    static int simul() {
        int answer = 0;

        // 두 개의 배열을 오름차순 정렬
        Arrays.sort(craneArr);
        Arrays.sort(boxArr);

        // 불가능 예외처리
        if (craneArr[N - 1] < boxArr[M - 1]) {
            return -1;
        }

        boolean[] visited = new boolean[M]; // 상자 이동 여부
        int[] position = new int[N];        // 크레인별 탐색 위치
        int count = 0;                      // 옮긴 상자의 개수

        // 모든 크레인의 탐색 위치를 배열의 마지막으로 초기화
        Arrays.fill(position, M - 1);

        // 모든 상자를 옮길 때까지 시뮬레이션
        while (count < M) {

            // 가장 강한 크레인부터 탐색
            for (int i = N - 1; i >= 0; i--) {

                // 현재 크레인이 옮길 수 있는 상자 탐색
                while (position[i] >= 0) {

                    int idx = position[i];

                    // 다음 탐색 위치로 이동
                    position[i]--;

                    if (visited[idx]) {
                        continue;
                    }

                    // 크레인이 상자를 옮길 수 있다면
                    if (craneArr[i] >= boxArr[idx]) {
                        visited[idx] = true;
                        count++;

                        // 크레인 하나는 1분에 상자 하나만 이동 가능
                        break;
                    }
                }
            }

            // 모든 크레인이 한 번씩 작업하면 1분 경과
            answer++;
        }

        return answer;
    }

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        N = Integer.parseInt(br.readLine());

        craneArr = new int[N];

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            craneArr[i] = Integer.parseInt(st.nextToken());
        }

        M = Integer.parseInt(br.readLine());
        boxArr = new int[M];

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < M; i++) {
            boxArr[i] = Integer.parseInt(st.nextToken());
        }

        System.out.println(simul());
    }
}