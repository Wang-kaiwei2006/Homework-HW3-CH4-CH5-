package CH5;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Ch5_36 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			BufferedReader br = new BufferedReader(new FileReader("test1.txt")) ;
			
			String str1 = br.readLine();
			String str2 = br.readLine();
			
			System.out.println("寫入到檔案中的最後兩字串是");
			System.out.println(str1);
			System.out.println(str2);
			
			br.close();
		}catch (IOException e) {
			// TODO: handle exception
			System.out.println("輸出入的錯誤");
		}
	}

}
