class Main{

    public static void main(String[] args) {
        vehicle[] listVehicle = {
            new car("B 1234 ABC", 3),
            new car("D 9999 XYZ", 5)
        };

        System.out.println("=== SYSTEM MANAJEMEN PARKIR ===");

        for(vehicle vehicle : listVehicle) {
            vehicle.show();
            System.out.println("----------------------------");
        }
    }

}