package model;

public class furnizare {

    private long furnizareid;
    private long producatorid;
    private long produsid;
    private float pret;
    private java.sql.Date data_livrare;

    public furnizare(long furnizareid, long producatorid, long produsid,
                     float pret, java.sql.Date data_livrare) {
        this.furnizareid = furnizareid;
        this.producatorid = producatorid;
        this.produsid = produsid;
        this.pret = pret;
        this.data_livrare = data_livrare;
    }

    public long getFurnizareid() { return furnizareid; }
    public void setFurnizareid(long furnizareid) { this.furnizareid = furnizareid; }

    public long getProducatorid() { return producatorid; }
    public void setProducatorid(long producatorid) { this.producatorid = producatorid; }

    public long getProdusid() { return produsid; }
    public void setProdusid(long produsid) { this.produsid = produsid; }

    public float getPret() { return pret; }
    public void setPret(float pret) { this.pret = pret; }

    public java.sql.Date getData_livrare() { return data_livrare; }
    public void setData_livrare(java.sql.Date data_livrare) { this.data_livrare = data_livrare; }
}