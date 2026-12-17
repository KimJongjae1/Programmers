import java.util.*;
import java.lang.*;
import java.io.*;

// The main method must be in a class named "Main".
class Main {
    public static void main(String[] args)throws IOException {
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st=new StringTokenizer(br.readLine());
        int N=Integer.parseInt(st.nextToken());
        int M=Integer.parseInt(st.nextToken());
        String[] arr=new String[N];
        for(int i=0;i<N;i++){
            String str=br.readLine();
            arr[i]=str;
        }
        int diff=0;
        String ans="";
        for(int i=0;i<M;i++){
            int[] a=new int[26];
            int max=0;
            int n=0;
            
             for(int k=0;k<N;k++){
                 int idx=arr[k].charAt(i)-'A';
                a[idx]++;
                 if(a[idx]>max){
                     max=a[idx];
                     n=arr[k].charAt(i);
                 }else if(a[idx]==max){
                     n=Math.min(n,arr[k].charAt(i));
                 }
             }
            diff+=N-max;
            ans+=(char)n;
        }

        System.out.println(ans);
        System.out.println(diff);
        
    }
}