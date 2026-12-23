import java.util.*;
import java.lang.*;
import java.io.*;

class Main {
    static int[] diy={0,1,1,-1};
    static int[] dix={1,1,0,1};
    static int N;
    static int M;
    static int K;
    static int[][] arr;
    static Set<String> set;
    static List<String> list;
    static int ans;
    public static void main(String[] args)throws IOException {
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));

        arr=new int[19][19];
        for(int i=0;i<19;i++){
           StringTokenizer  st=new StringTokenizer(br.readLine());
            for(int k=0;k<19;k++){
                arr[i][k]=Integer.parseInt(st.nextToken());
            }
        }

        for(int i=0;i<19;i++){
            for(int k=0;k<19;k++){
                if(arr[i][k]==0)continue;
                if(check(arr,i,k)){
                    System.out.println(arr[i][k]);
                    System.out.println((i+1)+" "+(k+1));
                    return;
                }
            }
        }
        System.out.println(0);
    }
    public static boolean check(int[][] arr,int y,int x){
        boolean ret=false;
         Loop:for(int i=0;i<4;i++){
                int Y=y;
                int X=x;
                Y-=diy[i];
                X-=dix[i];
                if(Y>=0&&Y<19&&X>=0&&X<19){
                   if(arr[Y][X]==arr[y][x]) continue Loop;
                }
                Y=y;
                X=x;
             
                for(int k=1;k<=4;k++){
                    Y+=diy[i];
                    X+=dix[i];
                    if(Y<0||Y>=19||X<0||X>=19)continue Loop;
                    if(arr[Y][X]!=arr[y][x])continue Loop;
                }
                Y+=diy[i];
                X+=dix[i];
                if(Y>=0&&Y<19&&X>=0&&X<19){
                   if(arr[Y][X]==arr[y][x]) continue Loop;
                }
             
                ret=true;
                break;
            }
        return ret;
    }
}