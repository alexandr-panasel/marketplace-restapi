package com.marketplace.marketrestapi.service;

import com.marketplace.marketrestapi.entity.Product;
import java.util.List;

public interface ProductService {

  void createProduct(Product product);

  List<Product> listProducts();

  Product getProductByid(Long id);

  Product updateProduct(Long id, Product product);

  void deleteProduct(Long id);
}
