// U
// Ur
// Urv
// Urva
// Urvas
// Urvash
// Urvashi
import java.util.Scanner;
public class L {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter string: ");
        String s = sc.nextLine();
        
        L ans = new L();
        ans.pattern(s);
        sc.close();
    }
    void pattern(String s){
         for(int i=0;i<s.length();i++){ 
            for(int j=0;j<=i;j++){ 
                System.out.print(s.charAt(j)); 
            } 
            System.out.println();
        }
    }
}