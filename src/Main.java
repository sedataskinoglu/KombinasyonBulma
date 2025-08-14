import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        int n,r;
        double kombinasyon;

        Scanner sc = new Scanner(System.in);

        System.out.print("c(n,r) icin kümenin eleman sayisini giriniz(n):");
        n =sc.nextInt();

        System.out.print("c(n,r) icin farkli gruplarin sayisini giriniz(r):");
        r= sc.nextInt();

        int total =1 ;
        for (int i =1 ; i<=n ; i++){
            total*=i;
        }

        int totalB= 1;
        for (int j=1 ; j<= r ; j++){
            totalB*=j;
        }

        int totalC=1;
        for (int k=1; k<= (n-r) ; k++){
            totalC*=k;
        }

        kombinasyon = total / (totalB * totalC) ;
        System.out.println("Kombinasyonun sonucu :" +kombinasyon);






    }
}