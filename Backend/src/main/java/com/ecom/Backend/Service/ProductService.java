package com.ecom.Backend.Service;

import com.ecom.Backend.Model.Product;
import com.ecom.Backend.Repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    @Autowired
    ProductRepo repo;
    public List<Product> listAllProduct() {
        return repo.findAll();
    }

    public Product getProductById(int id) {
            return repo.findById(id).orElse(new Product());
    }

    public Product addorUpdateProduct(Product product, MultipartFile imageFile) throws IOException {

        // These are the operations for saving the image in the Product table and convert Image into bytes to be stored.
        product.setImageName(imageFile.getOriginalFilename());
        product.setImageType(imageFile.getContentType());
        product.setImageData(imageFile.getBytes());

        return repo.save(product);
    }

    public boolean deleteProduct(int id) {
        Optional<Product> product=repo.findById(id);
        if(product.isPresent()){
            repo.deleteById(id);
            return true;
        }
        return false;
    }

    public List<Product> searchProduct(String keyword) {
        return repo.searchProduct(keyword);
    }
}
