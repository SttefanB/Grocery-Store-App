package model;

public class clienti {

    private long clientid;
    private String nume;
    private String prenume;
    private String adresa;

    public clienti(long clientid, String nume, String prenume, String adresa) {
        this.clientid = clientid;
        this.nume = nume;
        this.prenume = prenume;
        this.adresa = adresa;
    }

    public long getClientid() { return clientid; }
    public void setClientid(long clientid) { this.clientid = clientid; }

    public String getNume() { return nume; }
    public void setNume(String nume) { this.nume = nume; }

    public String getPrenume() { return prenume; }
    public void setPrenume(String prenume) { this.prenume = prenume; }

    public String getAdresa() { return adresa; }
    public void setAdresa(String adresa) { this.adresa = adresa; }
}