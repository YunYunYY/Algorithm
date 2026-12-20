import java.io.*;
import java.util.*;


public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(bf.readLine());
		System.out.println((Integer.parseInt(st.nextToken())+1)*(Integer.parseInt(st.nextToken())+1)/(Integer.parseInt(st.nextToken())+1)-1);
	}

}