import java.util.concurrent.Callable;

public class TravelCost implements Callable<Double> {
    private TravelDetails travelDetails;

    public TravelCost(TravelDetails travelDetails){
        this.travelDetails=travelDetails;
    }
    @Override
    public Double call() throws Exception {
        double totalCost= travelDetails.calculateTotalCost();
        return totalCost;
    }
}
