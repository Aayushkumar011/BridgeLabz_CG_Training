package Day3;

import java.util.*;
public class SmartThermostatSeasonalEnergyModeSelector {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        char season = sc.next().charAt(0);
        int temp = sc.nextInt();
        String mode = "";
        String seasonName = "";
        int targetTemp = 0;

        if(season == 'S'){
            seasonName = "Summer";

            if(temp > 28){
                mode = "High Cool";
                targetTemp = 24;
            }
            else if(temp >= 23){
                mode = "Eco Cool";
                targetTemp = 26;
            }
            else{
                mode = "Fan Only";
                targetTemp = temp;
            }
        }
        else if(season == 'W'){
            seasonName = "Winter";

            if(temp < 16){
                mode = "High Heat";
                targetTemp = 22;
            }
            else if(temp <= 22){
                mode = "Eco Heat";
                targetTemp = 20;
            }
            else{
                mode = "Fan Only";
                targetTemp = temp;
            }
        }
        else{
            System.out.println("Invalid Season");
            return;
        }
        System.out.println("Season : " + seasonName + " | Temp : " + temp + "Mode : " + mode);
        System.out.println("Recommended Target Temperature" + targetTemp + "C");
    }
}
