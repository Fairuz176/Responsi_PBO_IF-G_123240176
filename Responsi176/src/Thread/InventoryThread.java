/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Thread;

/**
 *
 * @author Lab Informatika
 */
public class InventoryThread extends Thread {

    @Override
    public void run() {

        while(true){

            System.out.println(
                    "Monitoring stok inventory"
            );

            try{
                Thread.sleep(10000);
            }catch(Exception e){
                e.printStackTrace();
            }

        }

    }

}