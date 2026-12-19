package Day2;
import java.util.*;
public class SmartThermostatSeasonalEnergyModeSelector{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        char season = sc.next().charAt(0);
        int temp = sc.nextInt();
        String mode = "";

        if(season == 'S'){
            if(temp > 28){
                mode = "High Cool";
            } 
            else if(temp >= 23){
                mode = "Eco Cool";
            } 
            else {
                mode = "Fan Only";
            }
        } 
        else if(season == 'W'){
            if(temp < 16){
                mode = "High Heat";
            } 
            else if(temp <= 22){
                mode = "Eco Heat";
            } 
            else{
                mode = "Fan Only";
            }
        } 
        else {
            System.out.println("Invalid Season");
            return;
        }

        System.out.println("Season: " + (season == 'S' ? "Summer" : "Winter"));
        System.out.println("Temperature: " + temp + " C");
        System.out.println("Mode: " + mode);
    }
}