package Day2;
import java.util.*;
public class ThreeFactorLoanApproval {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int creditScore = sc.nextInt();
        double annualIncome = sc.nextDouble();
        double debtRatio = sc.nextDouble();

        if(creditScore < 600){
            System.out.println("Rejected");
        }
        else if(creditScore >= 750 && debtRatio <= 40){
            System.out.println("Approved(Prime 9.0%)");
        }
        else if(creditScore >= 600 && creditScore <= 749 && debtRatio <= 35 && annualIncome >= 400000){
            System.out.println("Approved(Standard 11.5%)");
        }
        else{
            System.out.println("Manual Review");
        }
    }
}
