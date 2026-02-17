package model;

public class producatori {

    private long producatorid;
    private String denumire;
    private String tara_origine;
    private String adresa;

    public producatori(long producatorid, String denumire,
                       String tara_origine, String adresa) {
        this.producatorid = producatorid;
        this.denumire = denumire;
        this.tara_origine = tara_origine;
        this.adresa = adresa;
    }

    public long getProducatorid() { return producatorid; }
    public void setProducatorid(long producatorid) { this.producatorid = producatorid; }

    public String getDenumire() { return denumire; }
    public void setDenumire(String denumire) { this.denumire = denumire; }

    public String getTara_origine() { return tara_origine; }
    public void setTara_origine(String tara_origine) { this.tara_origine = tara_origine; }

    public String getAdresa() { return adresa; }
    public void setAdresa(String adresa) { this.adresa = adresa; }
}