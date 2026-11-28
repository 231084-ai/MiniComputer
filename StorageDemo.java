/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import hardware.*;

public class StorageDemo {

    public static void main(String[] args) {
        Storage[] devices = new Storage[5];
        devices[0] = new HDD("Seagate", 1000, 7200);
        devices[1] = new SSD("Samsung", 500);
        devices[2] = new FlashMemory("SanDisk", 64);
        devices[3] = new SDCard("Kingston", 128);
        devices[4] = new NVMeSSD("WD Black", 1000);

        for (int i = 0; i < devices.length; i++) {
            devices[i].displaySpecs();
            double time = devices[i].write(10);
            System.out.println("Writing 10 GB took " + time + " seconds");
            System.out.println("Invalid write: " + devices[i].write(-5));
            System.out.println("------------------");
        }
    }
}
