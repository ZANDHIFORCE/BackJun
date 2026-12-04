package p12856;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

class Main{

    static boolean[][][] visited;
    static int N;
    static int[] s;
    static int[] cand = {9,3,1};
    static int[] comb = {0,0,0};
    static Queue<int[]> queue;

    public static void main(String[] args) throws Exception{
        //입력
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine().trim());

        s = new int[3];
        StringTokenizer st =  new StringTokenizer(br.readLine().trim());
        for(int i=0;i<N;i++){
            s[i] = Integer.parseInt(st.nextToken());
        }

        //3차원 visited
        visited = new boolean[61][61][61];


        //bfs int[]{ci cj ck turn}
        queue = new ArrayDeque<>();
        queue.add(new int[]{s[0], s[1], s[2], 0});
        visited[s[0]][s[1]][s[2]] = true;

        int minTurn=-1;
        while(!queue.isEmpty()){
            int[] temp = queue.poll();
            int ci = temp[0];
            int cj = temp[1];
            int ck = temp[2];
            int ct = temp[3];
            //System.out.println("%d, %d, %d, %d".formatted(ci, cj, ck, ct));


            //종료조건
            if(ci==0 && cj==0 && ck ==0){
                minTurn=ct;
                break;
            }

            //핵심로직
            combie(0,0, temp);
        }

        System.out.println(minTurn);

    }
    static void combie(int level, int flag, int[] temp){
        //종료조건
        if(level==3){
            //빼기
            int[] nt = new int[4];
            for(int i=0;i<3;i++) {
                nt[i] = Math.max(0, temp[i]-comb[i]);
            }
            //이미 방문되어있으면 나가기
            if(visited[nt[0]][nt[1]][nt[2]]){
                return;
            }
            //방문 아니면 방문처리
            visited[nt[0]][nt[1]][nt[2]] = true;
            //큐에 입력
            nt[3] = temp[3]+1;
            queue.add(nt);
        }
        //핵심로직
        for(int i=0;i<3;i++){
            //방문했다면 스킵
            if((flag & (1<<i)) != 0){
                continue;
            }
            //방문하지 않았다면 선택 후 dfs
            comb[level] = cand[i];
            combie(level+1, flag | (1<<i), temp);
        }
    }
}