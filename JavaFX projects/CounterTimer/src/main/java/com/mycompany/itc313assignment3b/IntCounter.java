/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.itc313assignment3b;

/**
 *
 * @author Joe
 */
public class IntCounter{
    int counter = 0;
    
    public IntCounter(int counter){
        this.counter = counter;
    }
    
    public void incrementCount(){
        counter++;
    }
    
    public int getCount(){
        return counter;
    }
    
    public void setCount(int counter){
        this.counter = counter;
    }
    
}

