package algoRM.backjoon.p11279;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.PriorityQueue;

public class Main {


    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();

        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for (int i = 0; i < N; i++) {
            int a = Integer.parseInt(br.readLine());

            if (a != 0) {
                pq.offer(a);
            } else {
                if (pq.isEmpty()) {
                    sb.append(0).append("\n");
                } else sb.append(pq.poll()).append("\n");
            }
        }
        System.out.print(sb);


    }

}
