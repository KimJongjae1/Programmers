import java.util.*;
import java.lang.*;
import java.io.*;

class Main {
    static int[] diy={0,1,0,-1};
    static int[] dix={-1,0,1,0};
    static int N;
    static int M;
    static int[][] arr;
    static List<int[]> list;
    static Set<Integer> set;
    public static void main(String[] args)throws IOException {
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st=new StringTokenizer(br.readLine());
        N=Integer.parseInt(st.nextToken());
        M=Integer.parseInt(st.nextToken());

        arr=new int[N][M];
        for(int i=0;i<N;i++){
            st=new StringTokenizer(br.readLine());
            for(int k=0;k<M;k++){
                arr[i][k]=Integer.parseInt(st.nextToken());
               
            }
        }
        int cnt=0;
        int max=0;
        for(int i=0;i<N;i++){
            for(int k=0;k<M;k++){
                if(arr[i][k]==1){
                    max=Math.max(BFS(i,k),max);
                    cnt++;
                }
               
            }
        }
        System.out.println(cnt);
        System.out.println(max);
    }
    public static int BFS(int y,int x){
        Queue<int[]> qu=new LinkedList<>();
        qu.offer(new int[]{y,x});
        arr[y][x]=0;
        int cnt=1;
        while(!qu.isEmpty()){
            int[] cur=qu.poll();
            
            for(int i=0;i<4;i++){
                int Y=cur[0]+diy[i];
                int X=cur[1]+dix[i];
                if(Y<0||Y>=N||X<0||X>=M)continue;
                if(arr[Y][X]==0)continue;
                arr[Y][X]=0;
                cnt++;
                qu.offer(new int[]{Y,X});
            }
        }
        return cnt;
    }
}