public class AssuranceVie extends Assurance {
    // Attributs spécifiques
    private int ageAssure;
    private double capitalGaranti;      // Montant versé en cas de décès
    private String beneficiaire;

    /**
     * Constructeur d'AssuranceVie
     */
    public AssuranceVie(String nomClient, double montantCotisation,
                        int ageAssure, double capitalGaranti, String beneficiaire) {
        super(nomClient, montantCotisation);
        this.ageAssure = ageAssure;
        this.capitalGaranti = capitalGaranti;
        this.beneficiaire = beneficiaire;
    }

    /**
     * Calcul de la prime pour l'assurance vie
     * Formule : Base × (1 + age/100) × (capitalGaranti/100000)
     *
     * Exemples :
     * - Base: 200€, Âge: 30 ans, Capital: 100 000€ → 200 × 1.30 × 1.0 = 260€
     * - Base: 200€, Âge: 50 ans, Capital: 200 000€ → 200 × 1.50 × 2.0 = 600€
     */
    @Override
    public double calculerPrime() {
        double coefficientAge = 1 + ageAssure / 100.0;
        double coefficientCapital = capitalGaranti / 100000.0;
        return getMontantCotisation() * coefficientAge * coefficientCapital;
    }

    @Override
    public String getTypeAssurance() {
        return "Vie";
    }

    // Getters
    public int getAgeAssure() {
        return ageAssure;
    }

    public double getCapitalGaranti() {
        return capitalGaranti;
    }

    public String getBeneficiaire() {
        return beneficiaire;
    }

    @Override
    public String toString() {
        return super.toString() +
                String.format(" | Type: %s | Âge: %d ans | Capital: %.0f€ | Bénéficiaire: %s | Prime annuelle: %.2f€",
                        getTypeAssurance(), ageAssure, capitalGaranti, beneficiaire, calculerPrime());
    }
}
