/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hardware;

public class FlashMemory extends Storage {

    public FlashMemory(String name, int totalCapacity) {
        super(name, totalCapacity);
    }

    @Override
    public String getType() {
        return "Flash Memory";
    }

   
    @Override
    public double read(int amount) {
        if (amount <= 0 || amount > getUsedCapacity()) {
            return -1;
        }
        return calculateTime(amount, 100);
    }

    
    @Override
    public double write(int amount) {
        if (store(amount) == false) {
            return -1;
        }
        return calculateTime(amount, 30);
    }
}