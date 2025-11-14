package com.marketplace.marketrestapi.service;

import com.marketplace.marketrestapi.entity.Product;
import com.marketplace.marketrestapi.exception.ProductNotFoundException;
import com.marketplace.marketrestapi.repository.ProductRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DefaultProductService implements ProductService {

  private static final Logger logger = LoggerFactory.getLogger(DefaultProductService.class);
  private final ProductRepository productRepository;

  @Override
  public void createProduct(Product product) {
    logger.info("create product");
    this.productRepository.save(product);
    logger.info("created = {}", product);
  }

  @Override
  public List<Product> listProducts() {
    logger.info("Fetched lsit of prodcuts");
    return this.productRepository.findAll();
  }

  @Override
  public Product getProductByid(final Long id) {
    return this.productRepository
        .findById(id)
        .orElseThrow(() -> new ProductNotFoundException("Product %s not found".formatted(id)));
  }

  @Override
  public Product updateProduct(final Long id, final Product productDetails) {
    return this.productRepository
        .findById(id)
        .map(
            product -> {
              product.setName(productDetails.getName());
              product.setDescription(productDetails.getDescription());
              product.setPrice(productDetails.getPrice());
              return this.productRepository.save(product);
            })
        .orElseThrow(() -> new ProductNotFoundException("Product %s not found".formatted(id)));
  }

  @Override
  public void deleteProduct(Long id) {
    if (this.productRepository.existsById(id)) {
      this.productRepository.deleteById(id);
    }else {
        throw new ProductNotFoundException("Product %s is not exist");
    }
  }
}
