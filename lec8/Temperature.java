package lec8;
import java.util.Scanner;

public class Temperature{
    public static void main(String[] args) {
        
        int tempC, tempF;
        Scanner in = new Scanner(System.in);
        System.out.println("Enter temperature in celcius");
        tempC=in.nextInt();
        tempF= (tempC * 9/5) + 32;
        System.out.println("Temperature in Farenheit is"+ tempF);
    }
    
}
