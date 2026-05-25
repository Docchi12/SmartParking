public class car extends vehicle{
    private double costHour = 5000;

    public car(String licensePlate, int parkinngDuration){
        super(licensePlate, parkinngDuration);
    }

    @Override
    public double calculateCost(){
        return getParkinngDuration() * costHour;
    }

    @Override
    public String getKindOfVehicles(){
        return "Mobil";
    }

}
