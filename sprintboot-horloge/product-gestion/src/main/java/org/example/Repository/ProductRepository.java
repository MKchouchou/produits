package org.example.repostory;

import org.example.model.Product;

import java.util.List;

public interface ProductRepository {

    public void save(Product product); //methode de creation d'un produit
    public Product getProductById(Long id); //recuperer un produit donc l'ID est fournir en parametre
    public List<Product> getAllProduct();  //lister tous les produits
    public Product update (Product product,Long id);//recherche le produit donc l'id est en parametre et le modifie avec le produit
    public void deleted(Long id); //supprime le produit dont l'ID  fournir en argument
}
