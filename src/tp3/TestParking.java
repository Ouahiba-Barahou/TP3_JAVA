package tp3;

public class TestParking {
    public static void main(String[] args){
        
        Vehicule[] v= new Vehicule[4];
        v[0]= new Voiture("12345-A-6","Toyota",4);
        v[1]= new Voiture("67890-B-6" ,"BMW",2);
        v[2]= new Moto("4567-C-6", "Yamaha", true);
        v[3]= new Camion("98765-D-6","Volvo_Truck", 1000);
        
        for (Vehicule veh : v) {
            veh.stationner();
            veh.afficher();
            System.out.println("\n");
        }

        System.out.println("\n Voitures seulement :");

        for (Vehicule veh : v) {
            if (veh instanceof Voiture) {
                veh.afficher();
            }
        }
        Vehicule x = new Moto("11C22","YAMAHA",true);
        Moto v1= (Moto)x;
        System.out.println("Downcasting réussi !");
        

    }    
}
