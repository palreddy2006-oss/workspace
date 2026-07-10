package encapsulation;

public class Clock {
	private int hr ;
	public void setHr(int hr) {
		if(hr >= 0 && hr <= 23) {
			this.hr = hr;
		}
		else {
			System.out.println("error");
		}
	}
	public int getHr() {
		return hr;
	}
	private int min;
	public void setMin(int min) {
		if(min >= 0 && min <= 59) {
			this.min = min;
		}
		else {
			System.out.println("error");
		}
	}
	public int getMin() {
		return min;
	}
	private int sec;
	public void setSec(int sec) {
		if(sec >= 0 && sec <= 59) {
			this.sec = sec;
		}
		else {
			System.out.println("error");
		}
	}
	public int getSec() {
		return sec;
	}
	Clock(int hr){
		if(hr >= 0 && hr <= 23) {
			this.hr = hr;
		}else {
			System.out.println("error");
		}
	}
	Clock(int hr,int min){
		this(hr);
		if(min >= 0 && min <= 59) {
			this.min = min;
		}
		else {
			System.out.println("error");
		}
	}
	Clock(int hr,int min,int sec){
		this(hr,min);
		if(sec >= 0 && sec <= 59) {
			this.sec = sec;
		}
		else {
			System.out.println("error");
		}
	}
	public void display() {
		System.out.println(hr +":"+ min +":"+ sec);
	}
}
