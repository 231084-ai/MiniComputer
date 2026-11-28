/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hardware;

public abstract class Storage {
    private String name;
    private int totalCapacity;   
    private int usedCapacity;   

    public Storage(String name, int totalCapacity) {
        this.name = name;
        if (totalCapacity > 0) {
            this.totalCapacity = totalCapacity;
        } else {
            this.totalCapacity = 1;   
        }
        this.usedCapacity = 0;
    }

    public String getName() {
        return name;
    }

    public int getTotalCapacity() {
        return totalCapacity;
    }

    public int getUsedCapacity() {
        return usedCapacity;
    }

    public int getAvailableCapacity() {
        return totalCapacity - usedCapacity;
    }

   
    public boolean store(int amount) {
        if (amount <= 0 || amount > getAvailableCapacity()) {
            return false;
        }
        usedCapacity = usedCapacity + amount;
        return true;
    }

    
    public boolean remove(int amount) {
        if (amount <= 0 || amount > usedCapacity) {
            return false;
        }
        usedCapacity = usedCapacity - amount;
        return true;
    }

    public void displaySpecs() {
        System.out.println("Name: " + name);
        System.out.println("Type: " + getType());
        System.out.println("Total capacity: " + totalCapacity + " GB");
        System.out.println("Used capacity: " + usedCapacity + " GB");
        System.out.println("Available capacity: " + getAvailableCapacity() + " GB");
    }


    protected double calculateTime(int amount, int speed) {
        return (amount * 1024.0) / speed;
    }

    public abstract String getType();

    public abstract double read(int amount);

    public abstract double write(int amount);
}