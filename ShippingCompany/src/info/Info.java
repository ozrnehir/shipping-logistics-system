package info;

public class Info {
	
	private String studentName;
	private String matricNumber;
	private String group;
	private String creationDate;
	private int totalLinesOfCode;
	
	public Info(String studentName, String marticNumber, String group, String creationDate, int totalLinesOfCode) {
		this.studentName = studentName;
		this.matricNumber = marticNumber;
		this.group = group;
		this.creationDate = creationDate;
		this.totalLinesOfCode = totalLinesOfCode;
	}



	public String getStudentName() {
		return studentName;
	}



	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}



	public String getMatricNumber() {
		return matricNumber;
	}



	public void setMatricNumber(String matricNumber) {
		this.matricNumber = matricNumber;
	}



	public String getGroup() {
		return group;
	}



	public void setGroup(String group) {
		this.group = group;
	}



	public String getCreationDate() {
		return creationDate;
	}



	public void setCreationDate(String creationDate) {
		this.creationDate = creationDate;
	}



	public int getTotalLinesOfCode() {
		return totalLinesOfCode;
	}



	public void setTotalLinesOfCode(int totalLinesOfCode) {
		this.totalLinesOfCode = totalLinesOfCode;
	}



	public void printMyInfo() {
	        System.out.println("*** My Info ***");
	        System.out.println("Student Name      : " + studentName);
	        System.out.println("Matriculation No. : " + matricNumber);
	        System.out.println("Group             : " + group);
	        System.out.println("Creation Date     : " + creationDate);
	        System.out.println("Lines of Code     : " + totalLinesOfCode);
	        System.out.println("********************");
	    }
}
