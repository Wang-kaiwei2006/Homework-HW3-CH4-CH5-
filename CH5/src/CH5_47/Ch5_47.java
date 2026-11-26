package CH5_47;

public class Ch5_47 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Car car1 = new Car("1號車");
		car1.start();
		
		for(int i=0;i<5;i++){
			try {
				Thread.sleep(1000);
				System.out.println("正在進行main()的處理工作");
			}catch(InterruptedException e){
			}
		}
	}

}

class Car extends Thread{
	private String name;
	
	public Car(String nm) {
		name = nm;
	}
	
	public void run(){
		for(int i=0;i<5;i++) {
			System.out.println("正在進行式" + name + "的處理工作");
		}
	}
}