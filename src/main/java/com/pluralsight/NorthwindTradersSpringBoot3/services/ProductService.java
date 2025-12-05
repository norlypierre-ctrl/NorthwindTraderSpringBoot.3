package com.pluralsight.NorthwindTradersSpringBoot3.services;

import com.pluralsight.NorthwindTradersSpringBoot3.models.Product;
import com.pluralsight.NorthwindTradersSpringBoot3.dao.interfaces.IProductDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final IProductDAO productDAO;

    @Autowired
    public ProductService(IProductDAO productDAO) {
        this.productDAO = productDAO;
    }

    public Product addProduct(Product product) {
        return productDAO.add(product);
    }

    public List<Product> getAllProducts() {
        return productDAO.getAllProducts();
    }

    public Product getProductById(int productId) {
        return productDAO.getProductById(productId);
    }

    public void updateProduct(int productId, Product product) {
        productDAO.update(productId, product);
    }

    public void deleteProduct(int productId) {
        productDAO.delete(productId);
    }
}