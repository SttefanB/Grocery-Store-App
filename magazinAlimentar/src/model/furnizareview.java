package model;
import java.sql.Date;

public class furnizareview {
	    private long id;
	    private String producator;
	    private String produs;
	    private float pret;
	    private Date data_livrare;
	    
	    public furnizareview(long id, String producator, String produs, float pret, Date dataLivrare) {
	        	this.id = id;
	        	this.producator = producator;
	        	this.produs = produs;
	        	this.pret = pret;
	        	this.data_livrare = dataLivrare;
	    }
	    
	    public long getId() {
	        return id;
	    }

	    public String getProducator() {
	        return producator;
	    }

	    public String getProdus() {
	        return produs;
	    }

	    public float getPret() {
	        return pret;
	    }

	    public Date getData_livrare() {
	        return data_livrare;
	    }
}
