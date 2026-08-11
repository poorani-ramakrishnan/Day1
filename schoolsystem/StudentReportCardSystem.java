package schoolsystem;
class StduentReportCard{
	int rollNo;
	int m1;
	int m2;
	int m3;
	int m4;
	int m5;
	int total;
	float avg;
	char grade;
	StduentReportCard(int rollNo,int m1,int m2,int m3,int m4,int m5){
		this.rollNo=rollNo;
		this.m1=m1;
		this.m2=m2;
		this.m3=m3;
		this.m4=m4;
		this.m5=m5;
		this.calResult();
	}
	void calResult() {
		total=m1+m2+m3+m4+m5;
		avg=total/5;
		if(avg>90) {
			grade='A';
		}
		else if(avg>80) {
			grade='B';
		}
		else if(avg>70) {
			grade='C';
		}
		else if(avg>60) {
			grade='D';
		}
		else {
			grade='E';
		}
		
		
		
	}
	
	
	void printValues() {
		
		System.out.println("Rollnumber:"+rollNo + " " + "Totalmark:"+total+"Average:"+ avg + "Grade:"+ grade);
	}
}
public class StudentReportCardSystem {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StduentReportCard sr=new StduentReportCard(101,10,20,30,40,50);
		StduentReportCard sr1=new StduentReportCard(102,90,80,80,90,70);
		sr.grade='P';
		sr.printValues();
		sr1.printValues();

	}

}
