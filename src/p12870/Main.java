package p12870;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class Main {
    static int N;
    static int[] sc;
    static int[] cd = {9, 3, 1};
    static int[] cb;
    static Map<String, Integer> memo;
    public static void main(String[] args) throws Exception{
        //입력
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine().trim());

        sc = new int[N];
        cb = new int[3];
        //메모이제이션 -> map<String, int> 1 2 3 4 -> 2
        memo = new HashMap<>();

        StringTokenizer st = new StringTokenizer(br.readLine().trim());
        for(int i=0;i<N;i++){
            sc[i] = Integer.parseInt(st.nextToken());
        }


        //bfs (좌표들 남은scv 시간)
        Queue<int[]> queue = new ArrayDeque<>();


        int[] first = Arrays.copyOf(sc, N+2);
        first[N] = N;
        queue.add(first);
        Arrays.sort(sc);
        memo.put(Arrays.toString(sc), 0);

        int minVal=-1;
        while(!queue.isEmpty()){
            //받기

            int[] temp = queue.poll();
            String id  = Arrays.toString(Arrays.copyOfRange(temp, 0, N));
            //System.out.println(Arrays.toString(temp));

            //종료조건
            if(temp[N]==0){
                minVal=temp[N+1];
                break;
            }
            //입력
            combi(temp, 0, 0, queue);
        }
        System.out.println(minVal);
    }

    //scv숫자만큼은 무조건 때려야함
    public static void combi(int[] temp, int level, int flag, Queue queue) {
        //종료조건
        if(level==3 || level>=temp[N]){
            int[] nTemp = Arrays.copyOf(temp, N+2);
            int deadScv = 0;
            for(int i=0;i<level;i++){
                int curHp = temp[cb[i]];
                int nextHp = Math.max(0, temp[cb[i]]-cd[i]);
                if(curHp>0 && nextHp==0){
                    deadScv++;
                    nextHp=0;
                }
                nTemp[cb[i]] = nextHp;
            }
            nTemp[N] = nTemp[N]-deadScv;
            nTemp[N+1]++;

            //메모이제이션 체크
            int[] tSc = Arrays.copyOfRange(nTemp, 0, N);
            Arrays.sort(tSc);
            String code = Arrays.toString(tSc);
            if(memo.getOrDefault(code, Integer.MAX_VALUE)<=nTemp[N+1]){
                return;
            }
            queue.add(nTemp);
            memo.put(code,nTemp[N+1]);

            return;
        }
        //핵심로직
        for(int i=N-1;i>=0;i--){
            //방문했으면 스킵
            if((flag &  1<<i)!=0){
                continue;
            }
            //scv가 레벨보다 높은데도 0을 픽하면 스킵
            if(level<temp[N] && temp[i]==0){
                continue;
            }
            //집어넣주기
            cb[level] = i;
            combi(temp, level+1, flag|1<<i, queue);
        }
    }

}
