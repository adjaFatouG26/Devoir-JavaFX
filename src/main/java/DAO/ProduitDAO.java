package DAO;

import com.example.panierclient.model.Produit;
import java.util.ArrayList;
import java.util.List;

public class ProduitDAO {

    private List<Produit> produits = new ArrayList<>();

    public void save(Produit p){
        produits.add(p);
    }

    public List<Produit> findAll(){
        return produits;
    }

}