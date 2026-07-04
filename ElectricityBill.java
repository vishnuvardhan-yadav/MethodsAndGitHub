public class ElectricityBill {

    int units = 250;
    int costPerUnit = 8;

    public void unitDetails() {
        System.out.println("******** Electricity Bill ********");
        System.out.println("Units Consumed : " + units);
        System.out.println("Cost Per Unit  : " + costPerUnit);
    }

    public static void calculateBill(ElectricityBill bill) {
        int totalBill = bill.units * bill.costPerUnit;
        System.out.println("Total Bill     : " + totalBill);
    }

    public static void main(String[] args) {
        ElectricityBill bill = new ElectricityBill();
        bill.unitDetails();
        calculateBill(bill);
    }
}