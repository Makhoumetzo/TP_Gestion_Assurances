public class AssuranceAuto extends Assurance {
    // Attributs spécifiques à l'assurance automobile
    private String immatriculation;
    private int puissanceFiscale;      // En chevaux fiscaux
    private int bonusMalus;            // 50 = 50% de bonus, 150 = 150% de malus

    /**
     * Constructeur d'AssuranceAuto
     * Utilise super() pour initialiser la partie "Assurance"
     */
    public AssuranceAuto(String nomClient, double montantCotisation,
                         String immatriculation, int puissanceFiscale, int bonusMalus) {
        // OBLIGATOIRE : appel du constructeur parent en premier
        super(nomClient, montantCotisation);

        // Initialisation des attributs spécifiques
        this.immatriculation = immatriculation;
        this.puissanceFiscale = puissanceFiscale;
        this.bonusMalus = bonusMalus;
    }

    /**
     * Redéfinition de la méthode abstraite calculerPrime()
     * Formule : Base × (1 + puissance×0.05) × (bonusMalus/100)
     *
     * Exemples :
     * - Base: 500€, Puissance: 6CV, Bonus: 50% → 500 × 1.30 × 0.50 = 325€
     * - Base: 500€, Puissance: 10CV, Malus: 150% → 500 × 1.50 × 1.50 = 1125€
     */
    @Override
    public double calculerPrime() {
        double coefficientPuissance = 1 + puissanceFiscale * 0.05;
        double coefficientBonusMalus = bonusMalus / 100.0;
        return getMontantCotisation() * coefficientPuissance * coefficientBonusMalus;
    }

    @Override
    public String getTypeAssurance() {
        return "Automobile";
    }

    // Getters pour les attributs spécifiques
    public String getImmatriculation() {
        return immatriculation;
    }

    public int getPuissanceFiscale() {
        return puissanceFiscale;
    }

    public int getBonusMalus() {
        return bonusMalus;
    }

    /**
     * Complète le toString() du parent avec les infos spécifiques
     */
    @Override
    public String toString() {
        return super.toString() +
                String.format(" | Type: %s | Immatriculation: %s | Puissance: %dCV | Bonus/Malus: %d%% | Prime annuelle: %.2f€",
                        getTypeAssurance(), immatriculation, puissanceFiscale, bonusMalus, calculerPrime());
    }
}
