public class Main {

    public static void main(String[] args) {
     Vehicle car =new Vehicle("HR16R4632",VehicleType.CAR);
     ParkingSystem  obj=new ParkingSystem();
     obj.parking("hr464178r",VehicleType.CAR);
     obj.unparking();
    }
}
