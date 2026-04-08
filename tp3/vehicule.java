package tp3;

public class vehicule {
 protected String matricule;
 protected String marque;
    public vehicule(String matricule, String marque) {
    	this.matricule = matricule;
    	this.marque =marque;
    }
   public void stationner() {
	   
	   System.out.println("le véhicule se gare dans le parkng");
    }
   public void afficher() {
	   System.out.println("Matricule:"+ matricule+", Marque:"+marque) ;
   }
   }
