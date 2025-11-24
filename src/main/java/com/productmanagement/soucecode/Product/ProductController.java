package com.productmanagement.soucecode.Product;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequestMapping("/TP04")
public class ProductController {
    // @GetMapping("/")
    // public String getProducts(Model model) {
    // model.addAttribute("content", "fragments/list_product");
    // model.addAttribute("contentName", "list_product");
    // model.addAttribute("pageTitle", "Product List");
    // return "index";
    // }

    // Task 1: http://localhost:8080/TP04/task1
    @GetMapping("/task1")
    public String task1() {
        return "task1";
    }

    // Task 2: http://localhost:8080/TP04/task2 (login form)
    @GetMapping("/task2")
    public String task2() {
        return "task2";
    }

    // Task 3: http://localhost:8080/TP04/task3 (signup form)
    @GetMapping("/task3")
    public String task3() {
        return "task3";
    }

    // Task 4: http://localhost:8080/TP04/task4 (updates list)
    @GetMapping("/task4")
    public String task4() {
        return "task4";
    }

    // Task 5: http://localhost:8080/TP04/task5 (dashboard)
    @GetMapping("/task5")
    public String task5() {
        return "task5";
    }

    @PostMapping("/login")
    public String handleLogin(@RequestParam("username") String username,
            @RequestParam("password") String password,
            Model model) {
        if (username.equals("DAVIN-Vatanak") && password.equals("123")) {
            return "redirect:/TP04/task5";
        } else {
            model.addAttribute("error", "Invalid username or password");
            return "task2";
        }
    }

}
