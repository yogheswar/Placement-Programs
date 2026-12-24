package methods;
import java.util.*;
class bike{
	int tyre(int bike_no) {
		int one_bike=2;
		return bike_no*one_bike;
	}
}
class car{
	int tyre(int car_no) {
		int one_car=4;
		return car_no*one_car;
	}
}
public class Tyre_problem {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int bike_no=sc.nextInt();
		int car_no=sc.nextInt();
		bike bike=new bike();
		int result_bike=bike.tyre(bike_no);
		car car=new car();
		int result_car=car.tyre(car_no);
		System.out.print(result_car+result_bike);
		sc.close();

	}

}
