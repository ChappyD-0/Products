package org.uv.products;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;

@Service
public class ServiceProduct{

    @Autowired
    private RepositoryProduct repositoryProduct;
    public ServiceProduct(RepositoryProduct repositoryProduct) {
        this.repositoryProduct = repositoryProduct;
    }

    public Product findById(Long id){
        Product product = repositoryProduct.findById(id).orElse(null);
        return product;
    }

    public ArrayList<Product> findAll(){
        ArrayList<Product> products = new ArrayList<>();
        repositoryProduct.findAll().iterator().forEachRemaining(products::add);
        return products;
    }

    public Product registerProduct(ProductRegisterDTO product){
        Product  newProduct = new Product();
        newProduct.setName(product.getName());
        newProduct.setPrice(product.getPrice());
        newProduct.setDescription(product.getDescription());
        repositoryProduct.save(newProduct);
        return newProduct;
    }

    public Boolean deleteById(Long id){
        Product product = repositoryProduct.findById(id).orElse(null);
        if(product == null){
            return false;
        }else {
            repositoryProduct.deleteById(id);
            return true;
        }
    }
}
