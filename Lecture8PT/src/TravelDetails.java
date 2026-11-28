public class TravelDetails {
    private int travelId;
    private String destination;
    private int noOfDays;
    private double costPerDay;

    public TravelDetails(int travelId, String destination, int noOfDays, double costPerDay) {
        this.travelId = travelId;
        this.destination = destination;
        this.noOfDays = noOfDays;
        this.costPerDay = costPerDay;
    }
    public double calculateTotalCost(){
        return noOfDays*costPerDay;
    }
}
