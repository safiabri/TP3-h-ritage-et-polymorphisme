package tp3;

public class testParking {
	public static void main(String[] args) {
	
  vehicule[]v =new vehicule[4];
  
  v[0] = new Voiture("C1", "Toyota", 4);
  v[1] = new Voiture("C2", "Honda", 5);
  v[2] = new moto("C789", "mmm", true);
  v[3] = new camion("D012", "cc", 10);
  
  for(vehicule veh :v) {
	  veh.stationner();
	  veh.afficher();
	  System.out.print("afficher le tableau");
	  
	  
  }
  for (vehicule veh : v) {
      if (veh instanceof Voiture) {
          veh.afficher();
          System.out.println("les véhicules de type voiture");
      }
  }
  
 }
 }
