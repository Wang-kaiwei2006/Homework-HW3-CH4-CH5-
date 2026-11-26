package CH5_55;

public class Ch5_55 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Company cmp = new Company();
		
		Driver drv1 = new Driver(cmp);
		drv1.start();
		
		Driver drv2 = new Driver(cmp);
		drv2.start();
	}

}		
class Company{
	private int sum = 0;
	public synchronized void add(int a) {
		int tmp = sum;
		System.out.println("目前合計的金額是"+tmp+"元");
		System.out.println("賺到" + a + "元了，");
		tmp = tmp + a;
		System.out.println("合計金額是" + tmp + "元");
		sum = tmp;
	}
}

class Driver extends Thread{
	private Company comp;
	
	public Driver(Company c) {
		comp =c;
	}
	
	public void run() {
		for(int i=0;i<3;i++) {
			comp.add(50);
		}
	}
}