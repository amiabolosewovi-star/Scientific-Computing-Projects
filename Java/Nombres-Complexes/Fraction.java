public class Fraction {
    public int numerateur;
    public int denominateur;

    // Constructeur par défaut et un constructeur avec parametre//
    public Fraction() {
    }
    public Fraction(int numerateur, int denominateur) {
        this.numerateur = numerateur;
        this.denominateur = denominateur;
    }

    // Méthode pour additionner deux fractions //
    public Fraction additionner(Fraction f) {
        Fraction resultat = new Fraction();
        resultat.numerateur = this.numerateur * f.denominateur + this.denominateur * f.numerateur;
        resultat.denominateur = this.denominateur * f.denominateur;
        resultat.reduire();
        return resultat;
    }

    // Méthode pour multiplier deux fractions //
    public Fraction multiplier(Fraction f) {
        Fraction resultat = new Fraction();
        resultat.numerateur = this.numerateur * f.numerateur;
        resultat.denominateur = this.denominateur * f.denominateur;
        resultat.reduire();
        return resultat;
    }
    // Méthode pour calculer le PGCD
    private int pgcd(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);
        int reste;
        while (b != 0) {
            reste = a % b;
            a = b;
            b = reste;
        }
        return a;
    }

    // Méthode pour réduire la fraction
    public void reduire() {
        int d = this.pgcd(numerateur, denominateur);
        this.numerateur /= d;
        this.denominateur /= d;
    }

    // Methode pour renvoyer la fraction //
    public String toString() {
        return this.numerateur + "/" + this.denominateur;
    }
}
