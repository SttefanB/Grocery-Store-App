package application;

import model.utilizatori;

public class usersession {
	private static usersession instance;
	private utilizatori user;
	
	private usersession(utilizatori user) {
		this.user=user;
	}
	
	public static void setinstance(utilizatori user) {
		instance= new usersession(user);
	}
	
	public static usersession getinstance() {
		return instance;
	}
	
	public utilizatori getuser() {
		return user;
	}
	
	public boolean isadmin() {
		return user.getrol()==utilizatori.rol.admin;
	}
}
