package tp3;

public class camion extends vehicule {
	private double chargeMax;
public camion(String matricule, String marque, double chargeMax){
	super(matricule, marque);
	this.chargeMax = chargeMax;
	
}

public void stationner() {
	System.out.print("le camion se gare dans une zone pour vehicule"
			+ " lourds");
}

public void afficher() {
	super.afficher();
	System.out.print("chargeMax"+chargeMax);
}
}
