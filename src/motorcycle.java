public class motorcycle extends vehicle{
    private double costHour = 2000;

    public motorcycle(String licensePlate, int parkinngDuration){
        super(licensePlate, parkinngDuration);
    }

    @Override
    public double calculateCost(){
        return getParkinngDuration() * costHour;
    }

    @Override
    public String getKindOfVehicles(){
        return "Motor";
    }
}
