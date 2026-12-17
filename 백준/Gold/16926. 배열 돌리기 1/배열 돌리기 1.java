import java.util.*;
import java.lang.*;
import java.io.*;

// The main method must be in a class named "Main".
class Main {
    static int[] diy={1,0,-1,0};
    static int[] dix={0,1,0,-1};
    static int N;
    static int M;
    public static void main(String[] args)throws IOException {
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st=new StringTokenizer(br.readLine());
        N=Integer.parseInt(st.nextToken());
        M=Integer.parseInt(st.nextToken());
        int R=Integer.parseInt(st.nextToken());

        int[][] arr=new int[N][M];
        int[][] order= new int[N][M];
        for(int i=0;i<N;i++){
            st=new StringTokenizer(br.readLine());
            for(int k=0;k<M;k++){
                arr[i][k]=Integer.parseInt(st.nextToken());
            }
        }
        int y=0;
        int x=0;
        for(int k=0;k<Math.min(N,M)/2;k++){
            for(int i=0;i<R;i++){
                rotate(arr,y,x,R,order);
            }
            y+=1;
            x+=1;
        }
       
        for(int i=0;i<N;i++){
            for(int k=0;k<M;k++){
                System.out.print(arr[i][k]+" ");
            } System.out.println();
        }
        
    }
    public static void rotate(int[][] arr,int y,int x,int R,int[][] order){
        int temp=arr[y][x];
        for(int t=0;t<4;t++){
            
            while(true){
                int Y=y+diy[t];
                int X=x+dix[t];
                if(Y<0||Y>=N||X<0||X>=M||order[Y][X]==R) {
                    break;
                }
                int t1=arr[Y][X];
                arr[Y][X]=temp;
                temp=t1;
                order[Y][X]++;
                
                y=Y;
                x=X;
            }
            
        }
        
        
    }
}