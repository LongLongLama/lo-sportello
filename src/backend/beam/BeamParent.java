package backend.beam;

public abstract class BeamParent {
	
	public BeamParent() {
		
	}
	
	
	
	/**
	 * Questo metodo deve settare tutti gli attributi dell'oggetto con i valori passati con csvString
	 * viene utilizzato nel fileservice...sembra inutile ma non lo e' XD
	 * @param csvString: stringa csv
	 * @return: oggetto stesso con gli attributi valorizzati
	 */
	public abstract BeamParent init(String csvString);
	
	public abstract String toCSVString();
	
	public abstract String csvHeader();

}
