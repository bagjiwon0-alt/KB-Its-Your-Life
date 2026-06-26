package ch00_algorithm.day3;

import java.util.*;

public class KeysAndRooms {
    static boolean canVisitAllRooms(List<List<Integer>> rooms) {
        // 예약 리스트 visited
        boolean[] visited = new boolean[rooms.size()];
        bfs(0,rooms,visited);
        for (boolean y : visited) {
            if (y == false) {
                System.out.println("다 돌수 없다.");
                return false;
            }
        }
        System.out.println("다 돈다");
        return true;
    }

    // bfs
    static void bfs (int start, List<List<Integer>> rooms, boolean[] visited){
        // Deque 만들기
        Queue<Integer> queue = new ArrayDeque<>();
        queue.offer(start);
        // 시작노드 예약
        visited[start] = true;
        while (!queue.isEmpty()){
            // 방문
            int cur = queue.poll();
            for ( int nxt : rooms.get(cur)){
                if ( visited[nxt] == false) {
                    // 예약하기
                    queue.offer(nxt);
                    // 예약 완료 상태로 변경
                    visited[nxt] = true;
                }
            }
        }
    }

    public static void main(String[] args) {
        // List.of()를 사용하여 이중 리스트를 초기화합니다.
        //  [[1,3],[3,0,1],[2],[0]]
        List<List<Integer>> rooms1 = List.of(
                List.of(1, 3),    // 0번 인덱스
                List.of(3, 0, 1), // 1번 인덱스
                List.of(2),       // 2번 인덱스
                List.of(0)        // 3번 인덱스
        );

        // [[1], [2], [3], []] 구조 만들기
        List<List<Integer>> rooms2 = List.of(
                List.of(1),    // 0번 인덱스
                List.of(2),    // 1번 인덱스
                List.of(3),    // 2번 인덱스
                List.of()      // 3번 인덱스 (빈 리스트)
        );
        // 결과를 변수에 담아서 출력하거나, 출력문 안에 바로 넣기
        System.out.println("--- [[1,3],[3,0,1],[2],[0]] ---");
        boolean result1 = canVisitAllRooms(rooms1);
        System.out.println("최종 리턴값: " + result1);

        System.out.println("\n--- [[1], [2], [3], []] ---");
        System.out.println("최종 리턴값: " + canVisitAllRooms(rooms2));
    }
}
