
package Day2;

public class HotelRoomTariffCalculator {
    public static void main(String[] args) {
        char room = 'D';
        int nights = 3;
        boolean peakSeason = true;
        boolean weekend = true;
        boolean breakfast = true;
        double baseRate = 0;

        if(room == 'S'){
            baseRate = 2500;
        }
        else if(room == 'D'){
            baseRate = 4000;
        }
        else if(room == 'U'){
            baseRate = 7000;
        }

        if(peakSeason){
            baseRate = baseRate + (baseRate * 25 / 100);
        }

        double nightlyRate = baseRate;

        if(weekend){
            nightlyRate += 500;
        }

        if(breakfast){
            nightlyRate += 350;
        }

        double total = nightlyRate * nights;
        System.out.println("Nightly Rate: " + nightlyRate);
        System.out.println("Number of Nights: " + nights);
        System.out.println("Total Amount: " + total);
    }
}
