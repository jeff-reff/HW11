public abstract class StateOfVendingMachine {
    public abstract void selectSnack(VendingMachine machine, String snackName);

    public abstract void payMoney(VendingMachine machine, double amount);

    public abstract void outputSnack(VendingMachine machine);

    public abstract String leftOverChange(VendingMachine machine);

    public abstract String getMachineState();
}
