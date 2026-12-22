package Day3;

import java.util.*;
public class CombinedAccessRightsChecker {
    public static void main(String[] Args){
        Scanner sc = new Scanner(System.in);
        int code = sc.nextInt();
        
        if(code%2 == 1){
            System.out.println("View : Yes");
        }
        else{
            System.out.println("View : No");
        }

        if(code%4 >= 2){
            System.out.println("Edit : Yes");
        }
        else{
            System.out.println("Edit : No");
        }

        if(code >= 4){
            System.out.println("Delete : Yes");
        }
        else{
            System.out.println("Delete : No");
        }
    }
}
