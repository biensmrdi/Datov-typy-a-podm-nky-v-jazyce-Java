import java.util.Scanner;

public class HlavniProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("--- Úkol 1 ---");
        System.out.print("Zadej věk studenta: ");
        int vek = sc.nextInt();
        System.out.println("Věk studenta je: " + vek);
        
        System.out.println();
        
        System.out.println("--- Úkol 2 ---");
        if (vek >= 18) {
            System.out.println("Přístup povolen");
        } else {
            System.out.println("Přístup zamítnut");
        }
        
        System.out.println();
        
        System.out.println("--- Úkol 3 ---");
        System.out.print("Zadej známku (1-5): ");
        int znamka = sc.nextInt();
        
        switch (znamka) {
            case 1:
                System.out.println("Výborný");
                break;
            case 2:
                System.out.println("Chvalitebný");
                break;
            case 3:
                System.out.println("Dobrý");
                break;
            case 4:
                System.out.println("Dostatečný");
                break;
            case 5:
                System.out.println("Nedostatečný");
                break;
            default:
                System.out.println("Neplatná známka");
                break;
        }
        
        System.out.println();
        
        System.out.println("--- Úkol 4 ---");
        System.out.print("Zadej známku studenta A: ");
        int znamkaA = sc.nextInt();
        System.out.print("Zadej známku studenta B: ");
        int znamkaB = sc.nextInt();
        
        if (znamkaA == znamkaB) {
            System.out.println("Stejný výsledek");
        } else if (znamkaA < znamkaB) {
            System.out.println("Student A má lepší známku");
        } else {
            System.out.println("Student B má lepší známku");
        }
        
        System.out.println();
        
        System.out.println("--- Úkol 5 ---");
        System.out.print("Zadej věk pro stipendium: ");
        int vekStipendium = sc.nextInt();
        System.out.print("Zadej známku pro stipendium: ");
        int znamkaStipendium = sc.nextInt();
        
        if (vekStipendium < 26 && (znamkaStipendium == 1 || znamkaStipendium == 2)) {
            System.out.println("Má nárok na stipendium");
        } else {
            System.out.println("Nemá nárok na stipendium");
        }
        
        sc.close();
    }
}
