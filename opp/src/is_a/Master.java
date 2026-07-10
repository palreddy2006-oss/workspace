package is_a;

public class Master extends Movie{
	String hero;
	String villan;
	int n2 =20;
	Master(){
		
	}
	
	Master(String director,String producer,String dop,String hero,String villan){
		super(director,producer,dop);
		this .hero  = hero;
		this .villan = villan;
	}
	public void display() {
		System.out.println(director);
		System.out.println(producer);

		System.out.println(dop);

		System.out.println(hero);

		System.out.println(villan);


	}

}
