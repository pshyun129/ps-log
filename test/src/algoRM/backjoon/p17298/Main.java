package algoRM.backjoon.p17298;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.StringTokenizer;

public class Main {

    static int N;           // 수열 크기
    static int[] arr;       // 제공되는 수열
    static int[] answer;    // 정답 배열
    static StringBuilder sb = new StringBuilder();

    static void makeAnswer() {

        answer = new int[N];
        ArrayDeque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < N; i++) {

            // 현재 원소가 스택 최상단 원소보다 크다면
            // 해당 원소의 오큰수는 현재 원소
            while (!stack.isEmpty() && arr[stack.peek()] < arr[i]) {
                answer[stack.pop()] = arr[i];
            }

            // 아직 오큰수를 찾지 못한 원소의 인덱스 저장
            stack.push(i);
        }

        // 끝까지 오큰수를 찾지 못한 원소는 -1 처리
        while (!stack.isEmpty()) {
            answer[stack.pop()] = -1;
        }

        // 정답 배열을 순서대로 StringBuilder에 추가
        for (int i = 0; i < N; i++) {
            sb.append(answer[i]).append(" ");
        }
    }

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );

        N = Integer.parseInt(br.readLine());

        StringTokenizer st = new StringTokenizer(br.readLine());

        arr = new int[N];

        for (int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        makeAnswer();

        System.out.print(sb);
    }
}