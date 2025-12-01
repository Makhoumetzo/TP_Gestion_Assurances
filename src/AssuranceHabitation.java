public class AssuranceHabitation extends Assurance {
    // Attributs spécifiques
    private String adresse;
    private double superficie;      // En m²
    private boolean zoneRisque;     // true = zone inondable/sismique

    /**
     * Constructeur d'AssuranceHabitation
     */
    public AssuranceHabitation(String nomClient, double montantCotisation,
                               String adresse, double superficie, boolean zoneRisque) {
        super(nomClient, montantCotisation);
        this.adresse = adresse;
        this.superficie = superficie;
        this.zoneRisque = zoneRisque;
    }

    /**
     * Calcul de la prime pour l'assurance habitation
     * Formule : Base × (1 + superficie/1000) × coefficientRisque
     * coefficientRisque = 1.3 si zone à risque, 1.0 sinon
     *
     * Exemples :
     * - Base: 300€, 100m², Pas de risque → 300 × 1.10 × 1.0 = 330€
     * - Base: 300€, 150m², Zone à risque → 300 × 1.15 × 1.3 = 448.50€
     */
    @Override
    public double calculerPrime() {
        double coefficientSuperficie = 1 + superficie / 1000.0;
        double coefficientRisque = zoneRisque ? 1.3 : 1.0;
        return getMontantCotisation() * coefficientSuperficie * coefficientRisque;
    }

    @Override
    public String getTypeAssurance() {
        return "Habitation";
    }

    // Getters
    public String getAdresse() {
        return adresse;
    }

    public double getSuperficie() {
        return superficie;
    }

    public boolean isZoneRisque() {
        return zoneRisque;
    }

    @Override
    public String toString() {
        return super.toString() +
                String.format(" | Type: %s | Adresse: %s | Superficie: %.0fm² | Zone à risque: %s | Prime annuelle: %.2f€",
                        getTypeAssurance(), adresse, superficie,
                        zoneRisque ? "Oui" : "Non", calculerPrime());
    }
}
