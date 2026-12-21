import java.util.*;
import java.lang.*;
import java.io.*;

class Main {
    static int[] diy={0,1,0,-1};
    static int[] dix={-1,0,1,0};
    static int[] dy={-1,1,0,0};
    static int[] dx={0,0,-1,1};
    static int N;
    static int M;
    static int K;
    public static void main(String[] args)throws IOException {
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st=new StringTokenizer(br.readLine());
        N=Integer.parseInt(st.nextToken());
        M=Integer.parseInt(st.nextToken());
        K=Integer.parseInt(st.nextToken());
        boolean[] dp=new boolean[N+1];
        int max=0;
        Queue<int[]> qu=new LinkedList<>();
        qu.offer(new int[]{0,1});
        while(!qu.isEmpty()){
            int[] cur=qu.poll();

            if(cur[0]>N)continue;
            if(dp[cur[0]]){
                continue;
            }
            dp[cur[0]]=true;
            
            max=Math.max(max,cur[0]);
            qu.offer(new int[]{cur[0]+M,cur[1]});
            qu.offer(new int[]{cur[0]+K,cur[1]});
            if(cur[1]>0)qu.offer(new int[]{cur[0]/2,0});
        }
        System.out.println(max);
    }
    
}