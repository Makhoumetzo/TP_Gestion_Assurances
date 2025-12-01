public class TestAssurance {

    public static void main(String[] args) {
        System.out.println("SYSTÈME DE GESTION D'ASSURANCES - SECURELIFE\n");

        // Création des contrats d'assurance
        Assurance[] portefeuille = new Assurance[6];

        // 2 Assurances Automobile
        portefeuille[0] = new AssuranceAuto("Amadou Diallo", 500, "DK-123-AB", 6, 50);
        portefeuille[1] = new AssuranceAuto("Fatou Sall", 500, "DK-456-CD", 10, 150);

        // 2 Assurances Habitation
        portefeuille[2] = new AssuranceHabitation("Moussa Ndiaye", 300, "Cité Keur Gorgui, Dakar", 100, false);
        portefeuille[3] = new AssuranceHabitation("Aïssatou Ba", 300, "Corniche Ouest, Dakar", 150, true);

        // 2 Assurances Vie
        portefeuille[4] = new AssuranceVie("Cheikh Fall", 200, 30, 100000, "Épouse");
        portefeuille[5] = new AssuranceVie("Mariama Sy", 200, 50, 200000, "Enfants");

        // Création du gestionnaire
        GestionnaireAssurance gestionnaire = new GestionnaireAssurance();

        // TEST 1 : Affichage individuel
        System.out.println("\nTEST 1 : AFFICHAGE D'UNE ASSURANCE INDIVIDUELLE");
        System.out.println("--------------------------------------------------");
        gestionnaire.afficherInfos(portefeuille[0]);

        // TEST 2 : Affichage de toutes les assurances
        System.out.println("\n\nTEST 2 : AFFICHAGE DE TOUTES LES ASSURANCES");
        System.out.println("--------------------------------------------------");
        gestionnaire.afficherInfos(portefeuille);

        // TEST 3 : Affichage filtré par type
        System.out.println("\n\nTEST 3 : AFFICHAGE FILTRÉ PAR TYPE");
        System.out.println("--------------------------------------------------");
        gestionnaire.afficherInfos(portefeuille, "Automobile");
        gestionnaire.afficherInfos(portefeuille, "Habitation");
        gestionnaire.afficherInfos(portefeuille, "Vie");

        // TEST 4 : Démonstration du polymorphisme
        System.out.println("\n\nTEST 4 : DÉMONSTRATION DU POLYMORPHISME");
        System.out.println("--------------------------------------------------");
        System.out.println("Calcul des primes pour chaque contrat :\n");
        for (Assurance a : portefeuille) {
            System.out.printf("%-20s | %-12s | Prime: %.2f€\n",
                    a.getNomClient(), a.getTypeAssurance(), a.calculerPrime());
        }

        // TEST 5 : Nombre total de contrats
        System.out.println("\n\nTEST 5 : NOMBRE TOTAL DE CONTRATS");
        System.out.println("--------------------------------------------------");
        System.out.println("Nombre de contrats créés : " + Assurance.getNombreContrats());

        // TEST 6 : Calcul du chiffre d'affaires
        System.out.println("\n\nTEST 6 : CHIFFRE D'AFFAIRES");
        System.out.println("--------------------------------------------------");
        double ca = gestionnaire.calculerChiffreAffaires(portefeuille);
        System.out.printf("Chiffre d'affaires annuel total : %.2f€\n", ca);

        // TEST 7 : Coût total sur plusieurs années
        System.out.println("\n\nTEST 7 : COÛT TOTAL SUR PLUSIEURS ANNÉES");
        System.out.println("--------------------------------------------------");
        Assurance assuranceTest = portefeuille[0];
        System.out.println("Client : " + assuranceTest.getNomClient());
        System.out.printf("Coût sur 5 ans : %.2f€\n", assuranceTest.calculerCoutTotal(5));
        System.out.printf("Coût sur 10 ans : %.2f€\n", assuranceTest.calculerCoutTotal(10));

        // TEST 8 : Assurance la moins chère
        System.out.println("\n\nTEST 8 : ASSURANCE LA MOINS CHÈRE");
        System.out.println("--------------------------------------------------");
        Assurance moinsChere = gestionnaire.trouverMoinsChere(portefeuille);
        System.out.println("Assurance la moins chère :");
        System.out.println(moinsChere);

        // TEST 9 : Prime moyenne
        System.out.println("\n\nTEST 9 : PRIME MOYENNE");
        System.out.println("--------------------------------------------------");
        double moyenne = GestionnaireAssurance.calculerPrimeMoyenne(portefeuille);
        System.out.printf("Prime annuelle moyenne : %.2f€\n", moyenne);

        System.out.println("\n\nFIN DES TESTS - MERCI !");
    }
}
