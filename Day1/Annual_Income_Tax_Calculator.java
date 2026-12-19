package Day1;
import java.util.*;
public class Annual_Income_Tax_Calculator{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double income = sc.nextDouble();
        double tax = 0;

        if(income > 300000){
            tax += (Math.min(income, 700000) - 300000) * 0.05;
        }
        if(income > 700000){
            tax += (Math.min(income, 1200000) - 700000) * 0.10;
        }
        if(income > 1200000){
            tax += (income - 1200000) * 0.15;
        }

        double cess = tax * 0.04;
        double totalTax = tax + cess;
        double netIncome = income - totalTax;
        System.out.println("Base Tax : Rs " + tax);
        System.out.println("Cess(4%) : Rs " + cess);
        System.out.println("Total Tax : Rs " + totalTax);
        System.out.println("Net Take-Home : Rs " + netIncome);
    }
}