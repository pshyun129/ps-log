package algoRM.backjoon.p1316;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    static String s;    // 검사할 문자열
    static int answer;  // 정답인 갯수
    static boolean[] alphabet;  // 검사용 배열


    // 검사용 메서드
    static void check() {
        alphabet = new boolean[26];

        int beforeAlphabet = 99;

        for (int i = 0; i < s.length(); i++) {
            // 현재 글자
            int nowAlphabet = s.charAt(i) - 'a';

            // 만약 이전 글자와 같으면 넘어감
            if (nowAlphabet == beforeAlphabet) {
                continue;
            } else {
                // 사용한 적 없으면 true, 이전글자에 저장
                if (!alphabet[nowAlphabet]) {
                    alphabet[nowAlphabet] = true;
                    beforeAlphabet = nowAlphabet;
                } else return;

            }

        }
        answer++;

    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());    // 시행 횟수
        answer = 0;

        for (int test_case = 1; test_case <= N; test_case++) {

            s = br.readLine();

            check();

        }

        System.out.print(answer);



    }

}
