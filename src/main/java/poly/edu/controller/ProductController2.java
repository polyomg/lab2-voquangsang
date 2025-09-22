package poly.edu.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import poly.edu.model.Product;

import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/product2")
public class ProductController2 {

    @GetMapping("/form")
    public String form() {
        return "product2";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute("p2") Product product) {
        return "product2";
    }

    @ModelAttribute("p1")
    public Product getDefaultP1() {
        return new Product("iPhone 30", 5000.0);
    }

    @ModelAttribute("p3")
    public Product getDefaultP3() {
        return new Product("Samsung S25", 999.9);

    }

    @ModelAttribute("items")
    public List<Product> getItems() {
        return Arrays.asList(
                new Product("A", 1.0),
                new Product("B", 12.0)
        );
    }
}
