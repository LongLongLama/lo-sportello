package backend.classes;

import backend.beam.BeamParent;

public class Classe extends BeamParent{
	private int IdClass;
	private String section;
	private int anno;
	
	public int getIdClass() {
		return IdClass;
	}
	public void setIdClass(int idClass) {
		IdClass = idClass;
	}
	public String getSection() {
		return section;
	}
	public void setSection(String section) {
		this.section = section;
	}
	public int getAnno() {
		return anno;
	}
	public void setAnno(int anno) {
		this.anno = anno;
	}
	public Classe(int idClass, String section, int anno) {
		super();
		IdClass = idClass;
		this.section = section;
		this.anno = anno;
	}
	@Override
	public String toCSVString() {
		
		return null;
	}
	@Override
	public Classe init(String csvString) {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public String csvHeader() {
		// TODO Auto-generated method stub
		return null;
	}
	

}
