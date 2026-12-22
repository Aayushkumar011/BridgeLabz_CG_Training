package Day3;

import java.util.*;
public class TrainArrivalTime {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int hour = sc.nextInt();
        int minute = sc.nextInt();
        int duration = sc.nextInt();

        int total = (hour * 60) + minute + duration;
        int days = total / 1440;
        int remaining = total % 1440;

        int arrivalHour = remaining / 60;
        int arrivalMinute = remaining % 60;

        System.out.println("Arrival Hour: " + arrivalHour);
        System.out.println("Arrival Minute: " + arrivalMinute);
        System.out.println("Days Ahead: " + days);
    }
}