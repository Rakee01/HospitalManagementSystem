public interface Billable {
    boolean addCharge(double amount);
    boolean payBill(double amount);
}
