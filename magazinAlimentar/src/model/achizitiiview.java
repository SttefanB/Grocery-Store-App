package model;
import java.sql.Date;
public class achizitiiview {
	  private long id;
	  private String client;
	  private String produs;
	  private Date data;
	  private int cantitate;
	  
	  public achizitiiview(long id, String client, String produs, Date data, int cantitate) {
	        this.id = id;
	        this.client = client;
	        this.produs = produs;
	        this.data = data;
	        this.cantitate = cantitate;
	    }

	    public long getId() {
	        return id;
	    }

	    public String getClient() {
	        return client;
	    }

	    public String getProdus() {
	        return produs;
	    }

	    public Date getData() {
	        return data;
	    }

	    public int getCantitate() {
	        return cantitate;
	    }
}
