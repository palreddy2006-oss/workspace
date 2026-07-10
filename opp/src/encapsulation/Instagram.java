package encapsulation;

public class Instagram {
	String name;
	private String pwd;
	public void setPwd(String pwd) {
		this.pwd=pwd;
	}
	public String getPwd() {
		return pwd;
	}

}
