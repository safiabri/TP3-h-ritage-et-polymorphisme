package tp3;

public class Voiture extends vehicule {
	private int nbPortes;
	
public Voiture (String matricule, String marque ,int nbPortes) {
	super(matricule, marque);
	this.nbPortes =nbPortes;
}

public void stationner() {
	System.out.print("la voiture se gare dans une place standard");
}

public void afficher() {
	super.afficher();
	System.out.print("nbPortes:"+nbPortes);
	


}

}
