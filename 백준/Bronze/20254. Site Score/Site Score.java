import java.io.*;
import java.util.*;


public class Main {
	public static void main(String[] args) throws IOException {
		BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(bf.readLine());
		System.out.println(Integer.parseInt(st.nextToken())*56+Integer.parseInt(st.nextToken())*24
		+Integer.parseInt(st.nextToken())*14+Integer.parseInt(st.nextToken())*6);
	}

}