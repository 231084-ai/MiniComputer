/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hardware;

public class SSD extends Storage {

    public SSD(String name, int totalCapacity) {
        super(name, totalCapacity);
    }

    @Override
    public String getType() {
        return "SSD";
    }

    // read speed = 550 MB/s
    @Override
    public double read(int amount) {
        if (amount <= 0 || amount > getUsedCapacity()) {
            return -1;
        }
        return calculateTime(amount, 550);
    }

    // write speed = 500 MB/s
    @Override
    public double write(int amount) {
        if (store(amount) == false) {
            return -1;
        }
        return calculateTime(amount, 500);
    }
}
