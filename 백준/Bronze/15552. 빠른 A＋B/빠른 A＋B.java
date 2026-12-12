import java.io.*;
import java.util.*;

public class Main {
	public static void main(String[] args) throws IOException{
		BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
		int a = Integer.parseInt(bf.readLine());
		StringBuilder sb = new StringBuilder();
		for(int i=0;i<a;i++){
		    StringTokenizer st = new StringTokenizer(bf.readLine());
		    sb.append(Integer.parseInt(st.nextToken())+Integer.parseInt(st.nextToken())+"\n");
		}
		System.out.print(sb);
	}
	
}