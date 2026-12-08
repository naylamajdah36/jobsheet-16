public class percobaan1 {
    public static int faktorialRekursif(int n) {
        if (n==0) {
            return (1);
        } else {
            return (n * faktorialRekursif(n-1));
        }
    }

    public static int faktorialIteratif(int n) {
        int faktor = 1;
        for (int i=n; i>=1; i--) {
            faktor = faktor * i;
        }
        return faktor;
    }

    public static void main(String[] args) {
        System.out.println("Faktorial Rekursif dari 5 adalah: " + faktorialRekursif(5));
        System.out.println("Faktorial Iteratif dari 5 adalah: " + faktorialIteratif(5));
    }
}