public abstract class Assurance {
    // Attributs privés (encapsulation)
    private String numeroContrat;
    private String nomClient;
    private double montantCotisation;

    // Attribut statique : partagé par toutes les instances
    private static int compteurContrats = 0;

    /**
     * Constructeur de la classe Assurance
     * Génère automatiquement un numéro de contrat unique
     */
    public Assurance(String nomClient, double montantCotisation) {
        this.nomClient = nomClient;
        this.montantCotisation = montantCotisation;

        // Incrémentation du compteur et génération du numéro
        compteurContrats++;
        this.numeroContrat = String.format("ASS%04d", compteurContrats);
    }

    // Méthodes abstraites : DOIVENT être implémentées par les sous-classes
    public abstract double calculerPrime();
    public abstract String getTypeAssurance();

    /**
     * Calcule le coût total sur plusieurs années
     * Utilise le polymorphisme : appelle calculerPrime() de la sous-classe
     */
    public double calculerCoutTotal(int nbAnnees) {
        return calculerPrime() * nbAnnees;
    }

    // Getters pour accéder aux attributs privés
    public String getNumeroContrat() {
        return numeroContrat;
    }

    public String getNomClient() {
        return nomClient;
    }

    public double getMontantCotisation() {
        return montantCotisation;
    }

    /**
     * Méthode statique : accessible sans créer d'instance
     * Retourne le nombre total de contrats créés
     */
    public static int getNombreContrats() {
        return compteurContrats;
    }

    /**
     * Représentation textuelle de l'assurance
     * Sera complétée par les sous-classes avec super.toString()
     */
    @Override
    public String toString() {
        return String.format("Contrat N°%s - Client: %s - Cotisation mensuelle: %.2f€",
                numeroContrat, nomClient, montantCotisation);
    }
}
