public abstract class vehicle implements vehicleParking{
    private String licensePlate;
    private int parkinngDuration;

    public vehicle(String licensePlate, int parkinngDuration){
        this.licensePlate = licensePlate;
        this.parkinngDuration = parkinngDuration;
    }

    public String getLicensePlate(){
        return licensePlate;
    }

    public void setLicensePlate(String licensePlate){
        this.licensePlate = licensePlate;
    }

    public int getParkinngDuration(){
        return parkinngDuration;
    }

    public void setParkinngDuration(int parkinngDuration){
        if (parkinngDuration < 0){
            this.parkinngDuration = 0;
        } else {
            this.parkinngDuration = parkinngDuration;
        }
    }

    @Override
    public abstract double calculateCost();

    public abstract String getKindOfVehicles();

    @Override
    public void show(){
        System.out.println("Plat Nomor : " + licensePlate);
        System.out.println("Jenis      : " + getKindOfVehicles());
        System.out.println("Lama Parkir: " + parkinngDuration + " jam");
        System.out.println("Total Biaya: Rp " + calculateCost());
    }
}























