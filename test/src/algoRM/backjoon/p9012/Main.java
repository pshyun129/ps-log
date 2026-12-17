package algoRM.backjoon.p9012;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Stack;

public class Main {
    static String S;    // 괄호 문자열


    static int check() {

        ArrayDeque stack = new ArrayDeque<>();
        for (int i = 0; i < S.length(); i++) {
            char a = S.charAt(i);
            // '(' 면 추가
            if (a == '(') {
                stack.push(1);
            } else {
                // ')' 면 pop해봄
                if(stack.isEmpty()) return -1;
                stack.pop();
            }

        }
        if(stack.isEmpty()) return 1;
        return -1;

    }

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine());

        StringBuilder sb = new StringBuilder();

        for (int test_case = 0; test_case < T; test_case++) {

            S = br.readLine();

            if (check() == 1) {
                sb.append("YES").append("\n");
            }else sb.append("NO").append("\n");


        }
        System.out.print(sb);

    }



}
