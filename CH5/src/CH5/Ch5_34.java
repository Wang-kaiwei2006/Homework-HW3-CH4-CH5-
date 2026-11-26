package CH5;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.Buffer;

public class Ch5_34 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("請輸入字串");
		
		try {
			BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
			
			String str = br.readLine();
			
			System.out.println("以輸入字串"+str);
		}catch (IOException e) {
			// TODO: handle exception
			System.out.println("輸入輸出有誤");
		}
	
	}
	

}
