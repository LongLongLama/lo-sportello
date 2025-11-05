package backend.classes;

public class Amministratore {
	private String username;
	private String pwd;
	private boolean attivo;
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPwd() {
		return pwd;
	}
	public void setPwd(String pwd) {
		this.pwd = pwd;
	}
	public boolean isAttivo() {
		return attivo;
	}
	public void setAttivo(boolean attivo) {
		this.attivo = attivo;
	}
	public Amministratore(String username, String pwd, boolean attivo) {
		super();
		this.username = username;
		this.pwd = pwd;
		this.attivo = attivo;
	}
	

}
