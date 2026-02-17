package model;

public class achizitii {

    private long achizitieid;
    private long clientid;
    private long produsid;
    private java.sql.Date data_achizitie;
    private int cantitate;

    public achizitii(long achizitieid, long clientid, long produsid,
                     java.sql.Date data_achizitie, int cantitate) {
        this.achizitieid = achizitieid;
        this.clientid = clientid;
        this.produsid = produsid;
        this.data_achizitie = data_achizitie;
        this.cantitate = cantitate;
    }

    public long getachizitieid() { return achizitieid; }
    public void setachizitieid(long achizitieid) { this.achizitieid = achizitieid; }

    public long getclientid() { return clientid; }
    public void setclientid(long clientid) { this.clientid = clientid; }

    public long getprodusid() { return produsid; }
    public void setprodusid(long produsid) { this.produsid = produsid; }

    public java.sql.Date getdata_achizitie() { return data_achizitie; }
    public void setdata_achizitie(java.sql.Date data_achizitie) { this.data_achizitie = data_achizitie; }

    public int getcantitate() { return cantitate; }
    public void setcantitate(int cantitate) { this.cantitate = cantitate; }
}