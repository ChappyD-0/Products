package org.uv.products;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@CrossOrigin
@RequestMapping("product")
public class ControllerProduct {

    private final ServiceProduct serviceProduct;

    public ControllerProduct(ServiceProduct serviceProduct) {
        this.serviceProduct = serviceProduct;
    }

    @GetMapping("/ping")
    public ResponseEntity<String> ping() {
        return ResponseEntity.ok().body(" API UP");
    }

    @GetMapping("/all")
    public ResponseEntity<ArrayList<Product>> getAll() {
        ArrayList<Product> products =  serviceProduct.findAll();
        return ResponseEntity.ok().body(products);
    }

    @PostMapping
    public ResponseEntity<Product> save(@RequestBody ProductRegisterDTO product) {
        Product newproduct = serviceProduct.registerProduct(product);
        if  (newproduct == null)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();

        return ResponseEntity.ok().body(newproduct);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        boolean status =  serviceProduct.deleteById(id);
        if(status)
            return ResponseEntity.ok().build();
        else
            return ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
     public ResponseEntity<Product> update(@PathVariable Long id, @RequestBody ProductRegisterDTO product) {
     Product findPro = serviceProduct.findById(id);
     if (findPro != null) {
         serviceProduct.deleteById(id);
         return ResponseEntity.ok().build();
     }else {
         return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
     }
    }


}
