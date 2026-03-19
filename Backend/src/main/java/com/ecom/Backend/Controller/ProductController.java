package com.ecom.Backend.Controller;

import com.ecom.Backend.Model.Product;
import com.ecom.Backend.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class ProductController {
    @Autowired
    ProductService service;
    @GetMapping("/products")
    public ResponseEntity<List<Product>> listAllProducts(){

        return new ResponseEntity<>(service.listAllProduct(), HttpStatus.OK);
    }
    @GetMapping("/product/{id}")
    public ResponseEntity<Product> listAllProducts(@PathVariable int id){
        return new ResponseEntity<>(service.getProductById(id), HttpStatus.ACCEPTED);
    }

//    @PostMapping("/product") // @Request Part means the input is processed as 2 parts.
//    public ResponseEntity<?> addProduct(
//                                        @RequestPart("product") String productJson,
//                                        @RequestPart("imageFile") MultipartFile imageFile){
//        // ? means the return could be of Product type or of HTTP Status
//        // Name of image should be imageFile to match the name in axios in React Frontend otherwise it will give an error
//        try {
//            ObjectMapper mapper = new ObjectMapper();
//            Product product = mapper.readValue(productJson, Product.class);
//
//            Product savedProduct = service.addProduct(product, imageFile);
//            return ResponseEntity.status(HttpStatus.CREATED).body(savedProduct);
//
//        } catch (Exception e) {
//            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
//        }
//
//    }
@PostMapping("/product")
public ResponseEntity<?> addProduct(
        @RequestPart("product") String productJson,  // ← Change this
        @RequestPart("imageFile") MultipartFile imageFile) {
    try {
        ObjectMapper objectMapper = new ObjectMapper();
        Product product = objectMapper.readValue(productJson, Product.class);

        Product savedProduct = service.addorUpdateProduct(product, imageFile);
        return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);
    } catch (IOException e) {
        return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
    @GetMapping("/product/{id}/image")
    public ResponseEntity<byte[]> getProductImage(@PathVariable int id){
        Product product=service.getProductById(id);
        return new ResponseEntity<>(product.getImageData(),HttpStatus.OK);
    }
    @PutMapping("/product/{id}")
    public ResponseEntity<?> updateProduct(@RequestPart Product product,@RequestPart MultipartFile imageFile){
        Product updatedProduct=null;
        try{
            updatedProduct=service.addorUpdateProduct(product,imageFile);
            return new ResponseEntity<>(updatedProduct,HttpStatus.OK);
        }catch (IOException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }
    @DeleteMapping("/product/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable int id){
        if(service.deleteProduct(id))
            return new ResponseEntity<>("Deleted",HttpStatus.OK);
        return new ResponseEntity<>("Not Found",HttpStatus.NOT_FOUND);
    }
    @GetMapping("/products/search")
    public ResponseEntity<List<Product>> searchProduct(@RequestParam(required = false, defaultValue = "") String keyword){
        if (keyword == null || keyword.isBlank()) {
            return new ResponseEntity<>(service.listAllProduct(),HttpStatus.OK);
        }
        List<Product> searchedProduct=service.searchProduct(keyword);
        System.out.println(keyword); //This is to see in console when we hit the API
        return new ResponseEntity<>(searchedProduct,HttpStatus.OK);
    }

}
