/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
/**
 *
 * @author Joe
 */
public class ArrayRotation {

    public static void main(String[] args) {

        try{
            File file = new File("input.txt");
            Scanner input = new Scanner(file);

            String data = input.nextLine();

            String strSize = data.substring(0, 1);
            String strRotation = data.substring(2);
            int size = Integer.parseInt(strSize);
            int rotation = Integer.parseInt(strRotation);

            data = input.nextLine();
            data = data.replaceAll("\\s+","");

            int[] array = new int[size];

            Calculations.fillArray(size, data, array);
            Calculations.rotate(rotation, array);
            Calculations.print(array);

            input.close();
        }catch(FileNotFoundException e){
            System.out.println("an error occured.");
        }


    }
}
