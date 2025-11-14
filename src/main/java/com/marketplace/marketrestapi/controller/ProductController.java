package com.marketplace.marketrestapi.controller;

import com.marketplace.marketrestapi.entity.Product;
import com.marketplace.marketrestapi.service.ProductService;
import com.marketplace.marketrestapi.service.UserService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "api/products")
@RequiredArgsConstructor
public class ProductController {

  private final ProductService productService;
  private final UserService userService;

  @PostMapping
  public ResponseEntity<ProductResponse> createProduct(
      @RequestBody @Valid final ProductRequest request) {
    final Product product = new Product();
    product.setName(request.name());
    product.setDescription(request.description());
    product.setPrice(request.price());
    product.setOwner(this.userService.getUserById(request.ownerId()));
    this.productService.createProduct(product);
    final ProductResponse response =
        new ProductResponse(
            product.getId(),
            product.getName(),
            product.getDescription(),
            request.price(),
            request.ownerId());
    return new ResponseEntity<>(response, HttpStatus.CREATED);
  }

  @GetMapping
  public ResponseEntity<List<ProductResponse>> listProducts() {
    List<ProductResponse> products =
        this.productService.listProducts().stream()
            .map(
                product ->
                    new ProductResponse(
                        product.getId(),
                        product.getName(),
                        product.getDescription(),
                        product.getPrice(),
                        product.getOwner().getId()))
            .toList();
    return new ResponseEntity<>(products, HttpStatus.OK);
  }

  @GetMapping("/{id}")
  public ResponseEntity<ProductResponse> getProductById(@PathVariable Long id) {
    final Product product = this.productService.getProductByid(id);
    final ProductResponse response =
        new ProductResponse(
            product.getId(),
            product.getName(),
            product.getDescription(),
            product.getPrice(),
            product.getOwner().getId());
    return ResponseEntity.ok(response);
  }

  @PutMapping("/{id}")
  public ResponseEntity<ProductResponse> updateProduct(
      @PathVariable final Long id, @RequestBody final Product productDetails) {
    Product product = new Product();
    product.setName(productDetails.getName());
    product.setDescription(product.getDescription());
    product.setPrice(productDetails.getPrice());
    product.setOwner(this.userService.getUserById(productDetails.getId()));
    final Product productUpdate = this.productService.updateProduct(id, productDetails);
    final ProductResponse response =
        new ProductResponse(
            productUpdate.getId(),
            productUpdate.getName(),
            productUpdate.getDescription(),
            productUpdate.getPrice(),
            product.getOwner().getId());
    return new ResponseEntity<>(response, HttpStatus.OK);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteProduct(@PathVariable final Long id) {
    this.productService.deleteProduct(id);
    return ResponseEntity.noContent().build();
  }
}
