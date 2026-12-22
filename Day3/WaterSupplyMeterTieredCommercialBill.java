package Day3;

import java.util.Scanner;

public class WaterSupplyMeterTieredCommercialBill{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter water usage in kL: ");
        int usage = sc.nextInt();

        double charge = 0;
        double levy = 0;
        double rebate = 0;

        if(usage <= 20){
            charge = usage * 15;
        } 
        else if(usage <= 50){
            charge = (20 * 15) + (usage - 20) * 28;
        } 
        else{
            charge = (20 * 15) + (30 * 28) + (usage - 50) * 42;
        }

        if(usage < 15){
            rebate = 100;
        }

        if(usage > 60){
            levy = charge * 0.12;
        }

        double total = charge + levy - rebate;
        System.out.println("Usage Charge: Rs " + charge);

        if(levy > 0){
            System.out.println("Levy (12%): Rs " + levy);
        }
        if(rebate > 0){
            System.out.println("Rebate: Rs " + rebate);
        }
        System.out.println("Total: Rs " + total);
    }
}