package Day1;
import java.util.*;
public class Freight_Cargo_Tariff_Calculator{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Zone (N/S/E/W):");
        char zone = sc.next().toUpperCase().charAt(0);
        System.out.println("Enter Weight:");
        double weight = sc.nextDouble();
        System.out.println("Is Hazardous? (true/false):");
        boolean hazardous = sc.nextBoolean();
        System.out.println("Is Priority? (true/false):");
        boolean priority = sc.nextBoolean();

        double rate = 0;

        if(zone == 'N'){
            rate = 12;
        } 
        else if(zone == 'S'){
            rate = 15;
        } 
        else if(zone == 'E'){
            rate = 18;
        } 
        else if(zone == 'W'){
            rate = 14;
        } 
        else {
            System.out.println("Invalid Zone");
            return;
        }

        double base = weight * rate;
        double heavyFee = 0;
        double hazardFee = 0;

        if(weight > 50){
            heavyFee = base * 0.10;
        }
        if(hazardous){
            hazardFee = 500;
        }

        double total = base + heavyFee + hazardFee;
        if(priority){
            total = total * 1.25;
        }

        System.out.println("Zone Base Charge : Rs " + base);
        System.out.println("Heavy Fee (10%) : Rs " + heavyFee);
        System.out.println("Hazard Escort Fee : Rs " + hazardFee);
        System.out.println("Priority Total : Rs " + total);
    }
}