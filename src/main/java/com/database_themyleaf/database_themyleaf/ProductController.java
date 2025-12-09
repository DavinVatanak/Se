package com.database_themyleaf.database_themyleaf;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.lang.NonNull;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.Valid;

@Controller
public class ProductController {
    // you can inject ProductRepository here by using Autowired but not recommended
    // @Autowired
    // private ProductRepository productRepository;
    private ProductRepository productRepository;
    private UserRepository userRepository;

    public ProductController(ProductRepository productRepository, UserRepository userRepository) {
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }

    private UserEntity getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found: " + username));
    }

    @GetMapping("/")
    public String getProducts(Model model) {
        UserEntity user = getCurrentUser();
        List<ProductEntity> products = productRepository.findByUser(user);
        model.addAttribute("productTitle", "Product List");
        model.addAttribute("products", products);
        model.addAttribute("content", "fragments/list_product");
        model.addAttribute("name_fragment", "list_product");
        return "product";
    }

    @GetMapping("/createProduct")
    public String getProduct(Model model) {
        model.addAttribute("productTitle", "Create Product");
        model.addAttribute("content", "fragments/form");
        model.addAttribute("name_fragment", "formFragment");
        model.addAttribute("productForm", new ProductDTO());
        return "product";
    }

    private String pathUpload = "images/";

    @PostMapping("/save-product")
    public String saveProduct(@Valid @ModelAttribute("productForm") ProductDTO productForm, BindingResult bindingResult,
            Model model) {
        if (bindingResult.hasErrors()) {
            // return to form with error message
            if (productForm.getImage().isEmpty()) {
                bindingResult.rejectValue("image", "error.productForm", "Image is required.");
            }
            model.addAttribute("titleHeader", "Create Product");
            model.addAttribute("content", "fragments/form");
            model.addAttribute("name_fragment", "formFragment");
            return "product";
        }

        ProductEntity product;
        // check existing if have product id so we have to find by id
        if (productForm.getId() != null) {
            product = productRepository.findById(productForm.getId()).orElse(new ProductEntity());
        } else {
            product = new ProductEntity();
        }
        product.name = productForm.getName();
        product.price = productForm.getPrice();
        product.description = productForm.getDescription();
        MultipartFile image = productForm.getImage();
        String imageUrl = "";
        if (image != null && !image.isEmpty()) {
            try {
                Path pathImage = Paths.get(pathUpload + image.getOriginalFilename());
                Files.createDirectories(pathImage.getParent());
                Files.write(pathImage, image.getBytes());
                imageUrl = "/files/" + image.getOriginalFilename();
            } catch (Exception e) {

            }
        }

        product.image_path = imageUrl;
        product.user = getCurrentUser();
        productRepository.save(product);
        return "redirect:/";
    }

    @GetMapping("/files/{file:.+}")
    public ResponseEntity<Resource> getFile(@PathVariable("file") String filename) {
        try {
            Path imageFile = Paths.get(pathUpload).resolve(filename);
            Resource resource = new UrlResource(imageFile.toUri());
            if (resource.exists() || resource.isReadable())
                return ResponseEntity.ok()
                        .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + resource.getFilename() + "\"")
                        .body(resource);
        } catch (Exception e) {
        }
        return ResponseEntity.badRequest().build();
    }

    @GetMapping("/product/edit/{id}")
    public String editProduct(@NonNull @PathVariable("id") Long id, Model model) {
        ProductEntity product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        model.addAttribute("productTitle", "Update Product");
        model.addAttribute("content", "fragments/form");
        model.addAttribute("name_fragment", "formFragment");
        ProductDTO productDTO = new ProductDTO();
        productDTO.setId(product.id);
        productDTO.setName(product.name);
        productDTO.setDescription(product.description);
        productDTO.setPrice(product.price);
        model.addAttribute("productForm", productDTO);
        return "product";
    }

    @PostMapping("/product/delete/{id}")
    public String deleteProduct(@NonNull @PathVariable("id") Long id, Model model) {
        ProductEntity productEntity = productRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Not found"));
        if(productEntity.image_path!=null){
            try {
                 Path file = Paths.get(pathUpload + productEntity.image_path.substring("/files/".length()));
                 Files.deleteIfExists(file);
            } catch (Exception e) {
            }
        }
        productRepository.delete(productEntity);
        return "redirect:/";
    }

    @GetMapping("/product-json")
    public ResponseEntity<List<ProductEntity>> getProductJson() {
        return new ResponseEntity<>(productRepository.findAll(), HttpStatus.OK);
    }
    @PostMapping(path="/product-post", consumes = "multipart/form-data")
    public ResponseEntity<ProductEntity> postProduct(@Valid @ModelAttribute ProductDTO productDTO) {   
        ProductEntity newProductEntity = new ProductEntity();
        newProductEntity.name =productDTO.getName();
        newProductEntity.description=productDTO.getDescription();
        newProductEntity.price=productDTO.getPrice();
        MultipartFile image = productDTO.getImage();
        String imageUrl = "";
        // try to reducable method right here
        if (image != null && !image.isEmpty()) {
            try {
                Path pathImage = Paths.get(pathUpload + image.getOriginalFilename());
                Files.createDirectories(pathImage.getParent());
                Files.write(pathImage, image.getBytes());
                imageUrl = "/files/" + image.getOriginalFilename();
            } catch (Exception e) {
            }
        }
        newProductEntity.image_path = imageUrl;
        // save product
        productRepository.save(newProductEntity);
        return new ResponseEntity<>(newProductEntity, HttpStatus.CREATED);
    }
    

    
}
