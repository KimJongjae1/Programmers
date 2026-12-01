import java.util.*;
import java.lang.*;
import java.io.*;

// The main method must be in a class named "Main".
class Main {
    static int[] diy={-1,-1,0,1,1,1,0,-1};
    static int[] dix={0,-1,-1,-1,0,1,1,1};
    static class fish{
        int n;
        int dir;
        fish(int n,int dir){
            this.n=n;
            this.dir=dir;
        }
    }
    static int ans;
    static Map<Integer,Integer> map;
    public static void main(String[] args)throws IOException {
    BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        fish[][] arr=new fish[4][4];
        map=new HashMap<>();
        for(int i=0;i<4;i++){
            StringTokenizer st=new StringTokenizer(br.readLine());

            for(int k=0;k<4;k++){
                int n=Integer.parseInt(st.nextToken());
                int dir=Integer.parseInt(st.nextToken())-1;

                arr[i][k]=new fish(n,dir);
                map.put(n,i*4+k);
            }
        }
        ans=arr[0][0].n;
        map.remove(arr[0][0].n);
        arr[0][0].n=-1; 
        map.put(-1,0);
        SharkMove(arr,ans);
        System.out.println(ans);
        
    }
    public static void FishMove(fish[][] arr){
        
        for(int i=1;i<=16;i++){
            if(!map.containsKey(i))continue;
            int xy=map.get(i);
            int y=xy/4;
            int x=xy%4;
            int dir=arr[y][x].dir;
            int cnt=0;
            while(cnt<8){
                dir%=8;
               int Y=y+diy[dir];
               int X=x+dix[dir];

               if(Y<0||Y>=4||X>=4||X<0){
                   dir++;
                   cnt++;
               } 
               else if(arr[Y][X]==null||arr[Y][X].n!=-1){
                   if(arr[Y][X]!=null)map.put(arr[Y][X].n,y*4+x);
                   map.put(arr[y][x].n,Y*4+X);
                   arr[y][x].dir=dir;
                   fish temp=arr[y][x];
                   arr[y][x]=arr[Y][X];
                   arr[Y][X]=temp;
                   break;
               }
               else{
                  dir++;
                  cnt++; 
               }
                
            }

            
        }
    }

    public static void SharkMove(fish[][] arr,int sum){
        fish[][] a=new fish[4][4];
        Map<Integer,Integer> dirmap=new HashMap<>();
        for(int i=0;i<4;i++){
            for(int k=0;k<4;k++){
               a[i][k]=arr[i][k];
                if(a[i][k]!=null) dirmap.put(arr[i][k].n,arr[i][k].dir);
            }
        }
        
        FishMove(arr);
        int Location=map.get(-1);
        int y=Location/4;
        int x=Location%4;

        int dir=arr[y][x].dir;
        for(int i=1;i<=3;i++){
            int Y=y+diy[dir]*i;
            int X=x+dix[dir]*i;
            
            if(Y<0||Y>=4||X<0||X>=4){
                ans=Math.max(ans,sum);
                break;
            }

            if(arr[Y][X]==null)continue;
            else{
                map.remove(arr[Y][X].n);
                map.put(-1,Y*4+X);
                
                fish temp=arr[Y][X];
                arr[Y][X]=arr[y][x];
                arr[y][x]=null;
                
                arr[Y][X].dir=temp.dir;
                
                SharkMove(arr,sum+temp.n);

                map.put(temp.n,Y*4+X);
                map.put(-1,y*4+x);
                
                arr[y][x]=arr[Y][X];
                arr[Y][X]=temp;
                
                arr[y][x].dir=dir;
                
                
            }
        }
        map.clear();
        for(int i=0;i<4;i++){
            for(int k=0;k<4;k++){
               arr[i][k]=a[i][k];
               if(arr[i][k]!=null){
                   map.put(arr[i][k].n,i*4+k);
                   arr[i][k].dir=dirmap.get(arr[i][k].n);
               } 
            }
        }
        
    }
}