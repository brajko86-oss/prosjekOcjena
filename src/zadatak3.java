import java.util.Scanner;

public class zadatak3 {
    public static void main(String[] args) {
        //Zadatak 3: Unijeti u program broj ocjena po želji,
        // ispisati prosjek ocjena. (int brojGodina = Integer.parseInt(sc.nextLine());)
        Scanner sc = new Scanner(System.in);

        System.out.println("Unesite broj ocjena koje želite uvrstiti u prosjek");
        int brojOcjena = sc.nextInt();

        int[] brojOcjenaZaProsjek = new int[brojOcjena];
        int sumaOcjena = 0;

        for (int i = 0; i < brojOcjena; i++) {
            System.out.println("unesite ocjenu: ");
            int ocjena = sc.nextInt();
            brojOcjenaZaProsjek[i] = ocjena;
            sumaOcjena += ocjena;


            System.out.println("ocjena: " + ocjena + " je ušla u prosijek");

        }
        double prosjekOcjena = (double) sumaOcjena / brojOcjena;
        System.out.println(prosjekOcjena + " je vaš prosijek unesenih ocjena");
    }
}
