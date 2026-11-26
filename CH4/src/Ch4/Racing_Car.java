package Ch4;

abstract class Vehicle{
	protected int speed;
	public void setSpeed(int s) {
		speed = s;
		System.out.println("將速度設為"+speed+"了");
	}
	abstract void show();
}

interface iVehicle{
//	void show();
	void vShow();
}

interface iMaterial{
	void mShow();
}
class Car implements iVehicle,iMaterial{
//class Car extends Vehicle{
	protected int num;
	protected double gas;
	
	public Car() {
		num=0;
		gas=0.0;
		System.out.println("生產了車子");
	}
	public Car(int n,double g) {
		num = n;
		gas = g;
		System.out.println("生產了車號為" + num + "汽油量為" + gas + "的車子");
	}
	
	public void setCar(int n,double g) {
		num=n;
		gas=g;
		System.out.println("將車號設為" + num + ",汽油量設為" + gas);
	}
	
	public void show() {
		System.out.println("將車號是" + num);
		System.out.println("汽油量是" + gas);
//		System.out.println("速度是"+speed);
	}
	
	public String toString() {
		String str = "車號" + num + "汽車量" + gas;
		return str;
	}
	
	public void vShow(){
		System.out.println("車號是"+num);
		System.out.println("汽油量是"+gas);
	}
	
	public void mShow(){
		System.out.println("車子的的材質是鐵");
	}
}


//class Plane implements iVehicle{
////class Plane extends Vehicle{
//	private int flight;
//	
//	public Plane(int f) {
//		flight = f;
//		System.out.println("產生了"+flight+"班次的飛機");
//	}
//	
//	public void show() {
//		System.out.println("飛機的班次是"+flight);
////		System.out.println("速度是"+speed);
//	}
//	
//	
//}

class RacingCar extends Car{
	private int course;
	
	public RacingCar() {
		course = 0;
		System.out.println("生產了賽車");
	}
	
	public RacingCar(int n,double g,int c){
		super(n,g);
		course = c;
		System.out.println("生產了賽車編號設為" + course + "的賽車");
	}
	
	public void setCourse(int c) {
		course = c;
		System.out.println("將賽車編號設為" + course);
	}
	
	public void Show() {//11頁
		System.out.println("賽車的車號是" + num);
		System.out.println("汽油量是" + gas); 
		System.out.println("賽車編號是" + course); 
	}
	
	public void newShow() {
		System.out.println("賽車的車號是" + num);
		System.out.println("汽油量是" + gas); 
		System.out.println("賽車編號是" + course); 
	}
}


