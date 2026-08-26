package S3;

import java.util.Arrays;
public class string {
    public static void main(String[] args) {
         array1 = {10, 20, 30};
         array2 = {40, 50, 60};      
         [] merged = new int[array1.length + array2.length];
        for (int i = 0; i < array1.length; i++) {
            merged[i] = array1[i];
        }
        for (int i = 0; i < array2.length; i++) {
            merged[array1.length + i] = array2[i];
        }
        System.out.println("Merged array:");
        for (int i = 0; i < merged.length; i++) {
            System.out.println(merged[i]);
        }

    }
}   