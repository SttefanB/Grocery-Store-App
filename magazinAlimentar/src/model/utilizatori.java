package model;

public class utilizatori {
	public enum rol {
	    admin,
	    client
	}
    private long userid;
    private String email;
    private String parola;
    private rol rol;

    public utilizatori(long userid, String email, String parola, rol rol) {
        this.userid = userid;
        this.email = email;
        this.parola = parola;
        this.rol = rol;
    }

    public long getuserid() { return userid; }
    public void setuserid(long userid) { this.userid = userid; }

    public String getemail() { return email; }
    public void setemail(String email) { this.email = email; }

    public String getparola() { return parola; }
    public void setparola(String parola) { this.parola = parola; }

    public rol getrol() { return rol; }
    public void setrol(rol rol) { this.rol = rol; }
}