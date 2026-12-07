
package com.vegkart.backend.Service;

import com.vegkart.backend.Entity.Products;
import com.vegkart.backend.Exception.ResourceNotFoundException;
import com.vegkart.backend.Repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class ProductService {

    private static final long MAX_IMAGE_SIZE =
            2L * 1024 * 1024;

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Products> getAllProducts() {
        return productRepository.findAll();
    }

    public Products getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Product not found with id: " + id
                        ));
    }

    public Products addProduct(Products product) {
        return productRepository.save(product);
    }

    public Products updateProduct(
            Long id, Products updatedProduct) {

        Products existingProduct = getProductById(id);

        existingProduct.setName(updatedProduct.getName());
        existingProduct.setCategory(updatedProduct.getCategory());
        existingProduct.setDescription(updatedProduct.getDescription());
        existingProduct.setPrice(updatedProduct.getPrice());
        existingProduct.setUnit(updatedProduct.getUnit());
        existingProduct.setStock(updatedProduct.getStock());
        existingProduct.setImageUrl(updatedProduct.getImageUrl());
        existingProduct.setSku(updatedProduct.getSku());
        existingProduct.setDiscount(updatedProduct.getDiscount());
        existingProduct.setFeatured(updatedProduct.isFeatured());

        // Do not overwrite the existing binary images here.
        // Image replacement is handled by uploadProductImages().

        return productRepository.save(existingProduct);
    }

    @Transactional
    public Products uploadProductImages(
            Long id,
            MultipartFile image1,
            MultipartFile image2,
            MultipartFile image3,
            MultipartFile image4
    ) throws IOException {

        // Validate every selected file before changing the product.
        validateOptionalImage(image1);
        validateOptionalImage(image2);
        validateOptionalImage(image3);
        validateOptionalImage(image4);

        Products product = getProductById(id);

        if (image1 != null && !image1.isEmpty()) {
            product.setImage1Name(image1.getOriginalFilename());
            product.setImage1Type(image1.getContentType());
            product.setImage1Data(image1.getBytes());
        }

        if (image2 != null && !image2.isEmpty()) {
            product.setImage2Name(image2.getOriginalFilename());
            product.setImage2Type(image2.getContentType());
            product.setImage2Data(image2.getBytes());
        }

        if (image3 != null && !image3.isEmpty()) {
            product.setImage3Name(image3.getOriginalFilename());
            product.setImage3Type(image3.getContentType());
            product.setImage3Data(image3.getBytes());
        }

        if (image4 != null && !image4.isEmpty()) {
            product.setImage4Name(image4.getOriginalFilename());
            product.setImage4Type(image4.getContentType());
            product.setImage4Data(image4.getBytes());
        }

        return productRepository.save(product);
    }

    private void validateOptionalImage(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            return;
        }

        if (file.getSize() > MAX_IMAGE_SIZE) {
            throw new IllegalArgumentException(
                    "Each image must be 2 MB or smaller."
            );
        }

        String contentType = file.getContentType();

        if (contentType == null ||
                !(contentType.equals("image/jpeg")
                        || contentType.equals("image/png")
                        || contentType.equals("image/webp")
                        || contentType.equals("image/gif"))) {

            throw new IllegalArgumentException(
                    "Only JPEG, PNG, WebP, and GIF images are allowed."
            );
        }
    }

    public void deleteProduct(Long id) {
        Products product = getProductById(id);
        productRepository.delete(product);
    }
}
