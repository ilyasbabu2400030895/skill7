package com.klu;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
public class AppController {

    @Autowired
    Service s;

    @PostMapping("/product")
    public String insertProduct(@RequestBody Product product) {
        return s.insertData(product);
    }

    @GetMapping("/product")
    public List<Product> retrive() {
        return s.retrivedata();
    }

    @PutMapping("/product/{id}")
    public String updateProduct(@PathVariable int id, @RequestBody Product product) {
        product.setId(id);
        return s.updateData(product);
    }

    @DeleteMapping("/product/{id}")
    public String deleteProduct(@PathVariable int id) {
        return s.deleteData(id);
    }
}
