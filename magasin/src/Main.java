public class Magasin {
    private int id;
    private String adresse;
    private int capacite;
    private Produit[] produits;
    private int nbProduits;

    public Magasin(int id, String adresse, int capacite) {
        this.id = id;
        this.adresse = adresse;
        this.capacite = capacite;
        this.produits = new Produit[50];
        this.nbProduits = 0;
    }

    public void ajouterProduit(Produit p) {
        if (nbProduits < 50) {
            produits[nbProduits] = p;
            nbProduits++;
        } else {
            System.out.println(" capacité maximale atteinte ");
        }
    }
