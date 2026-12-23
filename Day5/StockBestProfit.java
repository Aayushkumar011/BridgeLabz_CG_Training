package Day5;

public class StockBestProfit {
    public static void main(String[] args){
        int[] price = {70,15,50,30,65,40};
        int minPrice = price[0];
        int maxProfit = 0;
        int buyPrice = 0;
        int sellPrice = 0;
        for(int i=1;i<price.length;i++){
            if(price[i] - minPrice > maxProfit){
                maxProfit = price[i] - minPrice;
                buyPrice = minPrice;
                sellPrice = price[i];
            }
            minPrice = Math.min(minPrice,price[i]);
        }
        System.out.println(maxProfit);
        if (maxProfit > 0) {
            System.out.println(buyPrice);
            System.out.println(sellPrice);
        }
        
    }
}
