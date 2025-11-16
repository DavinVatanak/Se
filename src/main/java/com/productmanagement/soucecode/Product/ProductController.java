package com.productmanagement.soucecode.Product;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ProductController {
    @GetMapping("/")
    public String getProducts(Model model) {
        model.addAttribute("title", "List of Products");
        return "products";
    }

}
