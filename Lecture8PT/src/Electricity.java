public class Electricity {
    private int houseID;
    private int unitUsed;
    private double ratePerUnit;

    public Electricity(int houseID, int unitUsed, double ratePerUnit) {
        this.houseID = houseID;
        this.unitUsed = unitUsed;
        this.ratePerUnit = ratePerUnit;
    }
    public double totalBill(){
        return unitUsed*ratePerUnit;
    }
}
