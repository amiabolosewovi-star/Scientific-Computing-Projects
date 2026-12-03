public class Main {
    public static void main(String[] args) {

        // Fraction
        Fraction f1 = new Fraction(1, 2);
        Fraction f2 = new Fraction(3, 4);

        System.out.println("Fraction 1 : " + f1);
        System.out.println("Fraction 2 : " + f2);

        Fraction somme = f1.additionner(f2);
        System.out.println("Somme : " + somme);

        Fraction produit = f1.multiplier(f2);
        System.out.println("Produit : " + produit);

        System.out.println();

        // NombreComplexe
        NombreComplexe n1 = new NombreComplexe(2, 3);
        NombreComplexe n2 = new NombreComplexe(4, -1);

        System.out.println("Nombre complexe 1 : " + n1);
        System.out.println("Nombre complexe 2 : " + n2);

        NombreComplexe sommeComplexe = n1.additionner(n2);
        System.out.println("Somme : " + sommeComplexe);

        NombreComplexe produitComplexe = n1.multiplier(n2);
        System.out.println("Produit : " + produitComplexe);

        NombreComplexe conjugue = n1.conjuger();
        System.out.println("Conjugué de n1 : " + conjugue);

        System.out.println("Norme de n1 : " + n1.norme());
    }
}
