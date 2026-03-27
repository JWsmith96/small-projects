/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.itc313assignment3b;

import javafx.application.Platform;

/**
 *
 * @author Joe
 */
public class TextCounter extends javafx.scene.text.Text implements Runnable {
    
    private Thread t; //create thread
    private boolean suspended = true;
    IntCounter intCounter = new IntCounter(0);
    int setdelay = 10;
    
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
    
    public void delay(int result){
        setdelay = result;           
    }

    @Override
    public void run(){

        Runnable updater = new Runnable(){
            @Override
            public void run(){
                intCounter.incrementCount();
                setText(String.valueOf(intCounter.getCount())); //increment and update count
            }
        };

        try{
            while(!Thread.currentThread().isInterrupted()){ // checks for the interrupted flag	
                Thread.sleep(setdelay);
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
