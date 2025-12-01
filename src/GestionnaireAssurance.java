public class GestionnaireAssurance {

    /**
     * SURCHARGE 1 : Affiche une seule assurance
     */
    public void afficherInfos(Assurance a) {
        System.out.println("\n" + a.toString());
    }

    /**
     * SURCHARGE 2 : Affiche toutes les assurances d'un tableau
     * Démontre le polymorphisme : chaque type affiche ses propres infos
     */
    public void afficherInfos(Assurance[] assurances) {
        System.out.println("\n========== LISTE DE TOUTES LES ASSURANCES ==========");
        for (Assurance a : assurances) {
            System.out.println(a.toString());
        }
        System.out.println("====================================================");
    }

    /**
     * SURCHARGE 3 : Affiche uniquement les assurances d'un type spécifique
     * Filtre selon le type demandé
     */
    public void afficherInfos(Assurance[] assurances, String typeFiltre) {
        System.out.println("\n========== ASSURANCES DE TYPE: " + typeFiltre.toUpperCase() + " ==========");
        boolean trouve = false;
        for (Assurance a : assurances) {
            if (a.getTypeAssurance().equalsIgnoreCase(typeFiltre)) {
                System.out.println(a.toString());
                trouve = true;
            }
        }
        if (!trouve) {
            System.out.println("Aucune assurance de ce type trouvée.");
        }
        System.out.println("====================================================");
    }

    /**
     * Calcule le chiffre d'affaires total (somme de toutes les primes annuelles)
     * Utilise le polymorphisme : calculerPrime() appelle la bonne version
     */
    public double calculerChiffreAffaires(Assurance[] assurances) {
        double total = 0;
        for (Assurance a : assurances) {
            total += a.calculerPrime();
        }
        return total;
    }

    /**
     * BONUS : Trouve l'assurance la moins chère
     */
    public Assurance trouverMoinsChere(Assurance[] assurances) {
        if (assurances == null || assurances.length == 0) {
            return null;
        }

        Assurance moinsChere = assurances[0];
        for (Assurance a : assurances) {
            if (a.calculerPrime() < moinsChere.calculerPrime()) {
                moinsChere = a;
            }
        }
        return moinsChere;
    }

    /**
     * BONUS : Calcule la prime moyenne de toutes les assurances
     * Méthode STATIQUE : peut être appelée sans créer d'objet GestionnaireAssurance
     */
    public static double calculerPrimeMoyenne(Assurance[] assurances) {
        if (assurances == null || assurances.length == 0) {
            return 0;
        }

        double somme = 0;
        for (Assurance a : assurances) {
            somme += a.calculerPrime();
        }
        return somme / assurances.length;
    }
}
