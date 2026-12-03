public class NombreComplexe {

    public double partieEntiere;
    public double partieImaginaire;

    public NombreComplexe() {
    }

    public NombreComplexe(double partieentiere, double partieimaginaire) {
        this.partieEntiere = partieentiere;
        this.partieImaginaire = partieimaginaire;
    }

    public NombreComplexe additionner(NombreComplexe n) {
        NombreComplexe resultat = new NombreComplexe();
        resultat.partieEntiere = this.partieEntiere + n.partieEntiere;
        resultat.partieImaginaire = this.partieImaginaire + n.partieImaginaire;
        return resultat;
    }

    public NombreComplexe multiplier(NombreComplexe n) {
        NombreComplexe resultat = new NombreComplexe();
        resultat.partieEntiere = this.partieEntiere * n.partieEntiere
                - this.partieImaginaire * n.partieImaginaire;
        resultat.partieImaginaire = this.partieEntiere * n.partieImaginaire
                + this.partieImaginaire * n.partieEntiere;
        return resultat;
    }

    public NombreComplexe conjuger() {
        return new NombreComplexe(this.partieEntiere, -this.partieImaginaire);
    }

    public double norme() {
        return Math.sqrt(this.partieEntiere * this.partieEntiere
                + this.partieImaginaire * this.partieImaginaire);
    }

    @Override
    public String toString() {
        if (this.partieImaginaire < 0) {
            return this.partieEntiere + " " + this.partieImaginaire + "i";
        } else {
            return this.partieEntiere + "+" + this.partieImaginaire + "i";
        }
    }
}






