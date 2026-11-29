import java.io.*;
import java.util.*;


public class Main {
     public static void main(String[] args) throws Exception{
    	 BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
    	 
    	
    		int N=Integer.parseInt(br.readLine());
    	
        	 Queue<int[]> qu=new LinkedList<>();
        	StringTokenizer st=new StringTokenizer(br.readLine());
        	for(int i=0;i<N;i++) {
        		qu.offer(new int[] {i,Integer.parseInt(st.nextToken())});
        	}
        	int[] ans=new int[N];
        	int cnt=1;
        	while(!qu.isEmpty()) {
        		int[] n=qu.poll();
        		n[1]--;
        		if(n[1]>0)qu.offer(n);
        		else ans[n[0]]=cnt;
        		
        		cnt++;
        	}
        	for(int i=0;i<N;i++) {
        		System.out.print(ans[i]+" ");
        	}
        	System.out.println();
        	
    }
     
}