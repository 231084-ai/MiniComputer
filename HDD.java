/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hardware;

public class HDD extends Storage {
    private int rpm;

    public HDD(String name, int totalCapacity, int rpm) {
        super(name, totalCapacity);
        this.rpm = rpm;
    }

    public int getRpm() {
        return rpm;
    }

    @Override
    public String getType() {
        return "HDD";
    }

    @Override
    public void displaySpecs() {
        super.displaySpecs();
        System.out.println("RPM: " + rpm);
    }

    // read speed = 120 MB/s
    @Override
    public double read(int amount) {
        if (amount <= 0 || amount > getUsedCapacity()) {
            return -1;
        }
        return calculateTime(amount, 120);
    }

    // write speed = 100 MB/s
    @Override
    public double write(int amount) {
        if (store(amount) == false) {
            return -1;
        }
        return calculateTime(amount, 100);
    }
}