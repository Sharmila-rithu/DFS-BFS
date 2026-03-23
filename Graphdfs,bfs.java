import java.util.*;

public class Graph {
    static List<List<Integer>> list = new ArrayList<>();

    public static void DFS(int st, boolean[] vis){
        vis[st - 1] = true;
        System.out.print(st +  " ");

        for(int neigh: list.get(st - 1)){
            if(!vis[neigh - 1]){
                DFS(neigh, vis);
            }
        }

    }

    public static void BFS(int st, boolean[] vis){
        Queue<Integer> q = new ArrayDeque<>();

        vis[st- 1] = true;
        q.add(st);

        while(!q.isEmpty()){
            int cur = q.poll();
            System.out.print(cur + " ");
            for(int neigh: list.get(cur - 1)){
                if(!vis[neigh - 1]){
                    vis[neigh - 1] = true;
                    q.add(neigh);
                }
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int e = sc.nextInt();

        for (int i = 0; i < n; i++) {
            list.add(new ArrayList<>());
        }

        for (int i = 0; i < e; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();

            list.get(u-1).add(v);
            list.get(v-1).add(u);
        }

        for (int i = 0; i < n; i++) {
            System.out.print(i+1 + " -> ");
            for(int num: list.get(i)){
                System.out.print(num +" ");
            }
            System.out.println();
        }
        int st = sc.nextInt();
        boolean[] vis = new boolean[n];
        System.out.print("DFS: ");
        DFS(st, vis);
        System.out.println();

        Arrays.fill(vis, false);
        System.out.print("BFS: ");
        BFS(st, vis);
    }
}