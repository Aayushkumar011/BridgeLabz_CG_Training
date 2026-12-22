package Day4;

import java.util.*;
public class SaddlePoint  {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[][] arr = new int[3][3];

        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                arr[i][j] = sc.nextInt();
            }
        }
         
        boolean found = false;
        for(int i=0;i<3;i++){
            int min = arr[i][0];
            int col = 0;

            for(int j=1;j<3;j++){
                if(arr[i][j] < min){
                    min = arr[i][j];
                    col = j;
                }
            }
            boolean flag = true;
            for(int k=0;k<3;k++){
                if(arr[k][col] > min){
                    flag = false;
                    break;
                }

                if(flag){
                    found = true;
                    System.out.println("Saddle Point :-" + min);
                    System.out.println("Row" + (i+1));
                    System.out.println("Col" + (col+1));
                }
            }
        }
        if(!found)System.out.println("No Saddle Point");
    }
}
