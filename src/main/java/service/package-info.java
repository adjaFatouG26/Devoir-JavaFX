package service;

import DAO.ProduitDAO;
import com.example.panierclient.model.Produit;
import java.util.List;

public class Produitservice {

    private ProduitDAO dao = new ProduitDAO();

    public void ajouterProduit(Produit p){
        dao.save(p);
    }

    public List<Produit> afficherProduits(){
        return dao.findAll();
    }

}