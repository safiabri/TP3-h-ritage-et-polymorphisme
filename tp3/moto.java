package tp3;

public class moto extends vehicule {
    private boolean avecCasque;
 public moto(String matricule, String marque, boolean avecCasque){
	 super(matricule, marque);
	 this.avecCasque =avecCasque;
 }
public void stationner() {
	System.out.print("la moto se gare dans une place réservée aux duex"
			+ " roues");
}

public void  afficher() {
	super.afficher();
	System.out.print("avecCasque"+avecCasque);
	
}
}
