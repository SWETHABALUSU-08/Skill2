package com.product;

import com.product.dao.ProductDAO;
import com.product.entity.Product;
import com.product.util.HibernateUtil;

public class Main {
    
    public static void main(String[] args) {
        
        ProductDAO productDAO = new ProductDAO();
        
        // 1. INSERT - Create multiple products
        System.out.println("=== INSERTING PRODUCTS ===");
        Product p1 = new Product("Laptop", "Dell Laptop 16GB RAM", 45000.00, 10);
        Product p2 = new Product("Mouse", "Wireless Mouse", 500.00, 50);
        Product p3 = new Product("Keyboard", "Mechanical Keyboard", 2000.00, 30);
        Product p4 = new Product("Monitor", "24 inch LED Monitor", 12000.00, 15);
        
        productDAO.saveProduct(p1);
        productDAO.saveProduct(p2);
        productDAO.saveProduct(p3);
        productDAO.saveProduct(p4);
        
        // 2. RETRIEVE - Get product by id
        System.out.println("\n=== RETRIEVING PRODUCT ===");
        Product retrievedProduct = productDAO.getProduct(2L);
        if (retrievedProduct != null) {
            System.out.println("Retrieved: " + retrievedProduct);
        }
        
        // 3. UPDATE - Update price and quantity
        System.out.println("\n=== UPDATING PRODUCT ===");
        Product productToUpdate = productDAO.getProduct(1L);
        if (productToUpdate != null) {
            productToUpdate.setPrice(42000.00);
            productToUpdate.setQuantity(8);
            productDAO.updateProduct(productToUpdate);
        }
        
        // 4. DELETE - Delete discontinued product
        System.out.println("\n=== DELETING PRODUCT ===");
        productDAO.deleteProduct(3L);
        
        // Verify deletion
        System.out.println("\n=== VERIFYING DELETION ===");
        Product deletedProduct = productDAO.getProduct(3L);
        if (deletedProduct == null) {
            System.out.println("Product with id 3 has been deleted successfully");
        }
        
        HibernateUtil.shutdown();
    }
}
