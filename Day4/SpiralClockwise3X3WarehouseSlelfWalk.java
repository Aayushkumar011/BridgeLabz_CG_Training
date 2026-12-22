
package Day4;

import java.util.*;
public class SpiralClockwise3X3WarehouseSlelfWalk {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] arr = new int[3][3];
        ArrayList<Integer> l = new ArrayList<>();

        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                arr[i][j] = sc.nextInt();
            }
        }

        for(int i = 0; i < 3; i++){
            l.add(arr[0][i]);
        }
        l.add(arr[1][2]);

        for (int i = 2; i >= 0; i--) {
            l.add(arr[2][i]);
        }

        l.add(arr[1][0]);
        l.add(arr[1][1]);
        System.out.print(l);
    }
}
