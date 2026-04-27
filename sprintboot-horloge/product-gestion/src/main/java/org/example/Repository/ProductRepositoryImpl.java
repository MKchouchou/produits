package org.example.repostory;

import org.example.model.Product;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProductRepositoryImpl  implements org.example.repostory.ProductRepository {
    public Map <Long, Product> baseDonnee = new HashMap<>();// utilise comme BD

    public void save(Product product) {
        baseDonnee.put( product.getId(), product); //sauvegarder le produit dans la BD
    }

    public Product getProductById(Long id) {
        return baseDonnee.get(id);
    }

    public List<Product> getAllProduct() {
        return baseDonnee.values().stream().toList();
    }

    public Product update(Product product, Long id) {
        baseDonnee.put(id, product);
        return product ;
    }

    public void deleted(Long id) {
        baseDonnee.remove(id);
    }

}
