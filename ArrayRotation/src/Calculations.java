/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Joe
 */
public class Calculations {

    public static void fillArray(int size, String data, int[] array){
            for(int i = 0; i < size; i++){
                char temp;
                temp = data.charAt(i);
                array[i] = Character.getNumericValue(temp);
            }
    }

    public static void rotate(int rotation, int[] array){
        while(rotation > 0)
            {
                int temp = array[0];
                for(int i = 0; i < array.length -1; i++)
                {
                    array[i++] = array[i];
                    i--;
                }
                array[array.length -1] = temp;
                rotation--;
            }
    }

    public static void print(int[] array){
        for(int i = 0; i < array.length; i++){
                System.out.println(array[i]);
            }
    }
}
