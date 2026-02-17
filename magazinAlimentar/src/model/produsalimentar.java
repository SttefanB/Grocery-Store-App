package model;

public class produsalimentar {

    private long produsid;
    private String denumire;
    private java.sql.Date data_producere;
    private java.sql.Date data_expirare;

    public produsalimentar(long produsid, String denumire,
                           java.sql.Date data_producere, java.sql.Date data_expirare) {
        this.produsid = produsid;
        this.denumire = denumire;
        this.data_producere = data_producere;
        this.data_expirare = data_expirare;
    }

    public long getProdusid() { return produsid; }
    public void setProdusid(long produsid) { this.produsid = produsid; }

    public String getDenumire() { return denumire; }
    public void setDenumire(String denumire) { this.denumire = denumire; }

    public java.sql.Date getData_producere() { return data_producere; }
    public void setData_producere(java.sql.Date data_producere) { this.data_producere = data_producere; }

    public java.sql.Date getData_expirare() { return data_expirare; }
    public void setData_expirare(java.sql.Date data_expirare) { this.data_expirare = data_expirare; }
}