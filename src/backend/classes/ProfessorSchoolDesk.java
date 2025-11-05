package backend.classes;

public class ProfessorSchoolDesk {
	private int rofessorCode;
	private int subjectCode;
	public int getRofessorCode() {
		return rofessorCode;
	}
	public void setRofessorCode(int rofessorCode) {
		this.rofessorCode = rofessorCode;
	}
	public int getSubjectCode() {
		return subjectCode;
	}
	public void setSubjectCode(int subjectCode) {
		this.subjectCode = subjectCode;
	}
	public ProfessorSchoolDesk(int rofessorCode, int subjectCode) {
		super();
		this.rofessorCode = rofessorCode;
		this.subjectCode = subjectCode;
	}

}
