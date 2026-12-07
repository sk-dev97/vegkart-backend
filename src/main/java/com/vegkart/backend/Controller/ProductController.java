
package com.vegkart.backend.Controller;

import com.vegkart.backend.Entity.Products;
import com.vegkart.backend.Service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "http://localhost:5173")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public ResponseEntity<List<Products>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Products> getProductById(
            @PathVariable Long id) {
        return ResponseEntity.ok(productService.getProductById(id));
    }

    @PostMapping
    public ResponseEntity<Products> addProduct(
            @RequestBody Products product) {
        Products savedProduct = productService.addProduct(product);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(savedProduct);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Products> updateProduct(
            @PathVariable Long id,
            @RequestBody Products product) {

        Products updatedProduct =
                productService.updateProduct(id, product);

        return ResponseEntity.ok(updatedProduct);
    }

    @PostMapping(
            value = "/{id}/images",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<Products> uploadProductImages(
            @PathVariable Long id,
            @RequestParam(value = "image1", required = false)
            MultipartFile image1,
            @RequestParam(value = "image2", required = false)
            MultipartFile image2,
            @RequestParam(value = "image3", required = false)
            MultipartFile image3,
            @RequestParam(value = "image4", required = false)
            MultipartFile image4
    ) throws IOException {

        Products updatedProduct =
                productService.uploadProductImages(
                        id, image1, image2, image3, image4
                );

        return ResponseEntity.ok(updatedProduct);
    }

    @GetMapping("/{id}/images/{imageNumber}")
    public ResponseEntity<byte[]> getProductImage(
            @PathVariable Long id,
            @PathVariable int imageNumber) {

        if (imageNumber < 1 || imageNumber > 4) {
            return ResponseEntity.badRequest().build();
        }

        Products product = productService.getProductById(id);

        byte[] imageData;
        String imageType;

        switch (imageNumber) {
            case 1 -> {
                imageData = product.getImage1Data();
                imageType = product.getImage1Type();
            }
            case 2 -> {
                imageData = product.getImage2Data();
                imageType = product.getImage2Type();
            }
            case 3 -> {
                imageData = product.getImage3Data();
                imageType = product.getImage3Type();
            }
            case 4 -> {
                imageData = product.getImage4Data();
                imageType = product.getImage4Type();
            }
            default -> {
                return ResponseEntity.badRequest().build();
            }
        }

        if (imageData == null || imageData.length == 0) {
            return ResponseEntity.notFound().build();
        }

        MediaType mediaType;

        try {
            mediaType = MediaType.parseMediaType(
                    imageType != null
                            ? imageType
                            : MediaType.APPLICATION_OCTET_STREAM_VALUE
            );
        } catch (IllegalArgumentException exception) {
            mediaType = MediaType.APPLICATION_OCTET_STREAM;
        }

        return ResponseEntity.ok()
                .contentType(mediaType)
                .body(imageData);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(
            @PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }
}
