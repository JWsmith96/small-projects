/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.itc313assignment3c;

import java.util.Random;
import javafx.application.Platform;
import javafx.scene.paint.Color;

/**
 *
 * @author Joe
 */
public class FlashingLight extends javafx.scene.shape.Circle implements Runnable {
    private Thread t;
    private boolean suspended = true;
    Random rand = new Random();
    
    public FlashingLight(double radius) {
            super(radius);
	}
    
    public void start(){
        if (suspended == true){
            t = new Thread(this);
            t.start();
            suspended = false;
        }else{
            return;
        }
    }
    
    public void pause(){
        suspended = true;
    }
    
    public synchronized void resume(){
        suspended = false;
        notify();
    }
    
    public void stop() {
	suspended = true;
	if (t != null) { // don't try to interrupt if thread not yet created
            t.interrupt(); // sets the interrupted flag
	}
    }

    @Override
    public void run(){

        Runnable updater = new Runnable(){
            @Override
            public void run(){
                //create color variables, fill with random numbers, update the setFill method
                float r = rand.nextFloat();
                float g = rand.nextFloat();
                float b = rand.nextFloat();
                setFill(Color.color(r, g, b));
            }
        };

        try{
            while(!Thread.currentThread().isInterrupted()){ // checks for the interrupted flag	
                Thread.sleep(20);
                Platform.runLater(updater);
                
                synchronized(this){
                    while(suspended){
                        wait();
                    }
                }
            }
        }catch(InterruptedException ie){
            return;
        }
    }
}
