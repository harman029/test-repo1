//encapsulation
public class school {
	private String Name;
	private int Roll_no;
	private String Stu_class;
	private int Age;
	private int Ph_number;
	
	public school(String Name, int Roll_no, String Stu_class, int Age, int Ph_number) {
		this.Name=Name;
		this.Roll_no=Roll_no;
		this.Stu_class=Stu_class;
		this.Age=Age;
		this.Ph_number=Ph_number;
	}
	
	public String get_Name() {
		return Name;
	}
	
	public int get_Roll_no() {
		return Roll_no;
	}
	
	public String get_Stu_class() {
		return Stu_class;
	}
	
	public int get_Age() {
		return Age;
	}
	
	public int get_Ph_number() {
		return Ph_number;
	}
	
	public void set_Name(String Name) {
		this.Name=Name;
	}
	
	public void set_Roll_no(int Roll_no) {
		this.Roll_no=Roll_no;
	}
	
	public void set_Stu_class(String Stu_class) {
		this.Stu_class=Stu_class;
	}
	
	public void set_Age(int Age) {
		this.Age=Age;
	}
	
	public void set_Ph_number(int Ph_number) {
		this.Ph_number=Ph_number;
	}

	public static void main(String[] args) {
		school s= new school("abc",34,"5 A",11,1111122222);
		System.out.println(s.get_Ph_number());
		
		s.set_Name("Radhika");
		System.out.println(s.get_Name());
		s.set_Roll_no(36);
		System.out.println(s.get_Roll_no());
		s.set_Stu_class("8 B");
		System.out.println(s.get_Stu_class());
		s.set_Age(15);
		System.out.println(s.get_Roll_no());
		s.set_Ph_number(1122112211);
		System.out.println(s.get_Ph_number());
		
	}

}
