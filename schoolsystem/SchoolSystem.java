package schoolsystem;
class Student{
	int rollNo;
	String sName;
	int age;
	String dep;
	double cgpa;
	char gender;
	void setValue(int rollNo,String sName,int age,String dep,double cgpa,char gender) {
		this.rollNo=rollNo;
		this.sName=sName;
		this.age=age;
		this.dep=dep;
		this.cgpa=cgpa;
		this.gender=gender;
		
		
	}
}
public class SchoolSystem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s1=new Student();
//		s1.rollNo=101;
//		s1.sName="poorani";
//		s1.age=19;
//		s1.dep="IT";
//		s1.cgpa=8.49;
//		s1.gender='F';
		s1.setValue(0, null, 0, null,0,'a');
		System.out.println(s1.rollNo + " "+s1.sName + " " + s1.age+ " " + s1.dep+ " " + s1.cgpa+ " "+ s1.gender);
		

	}

}
