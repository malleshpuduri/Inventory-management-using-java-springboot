package com.mallesh.inventory.controller;

import com.mallesh.inventory.entity.Product;
import com.mallesh.inventory.entity.Stock;
import com.mallesh.inventory.repository.ProductRepository;
import com.mallesh.inventory.repository.StockRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/stock")
public class StockController {

    @Autowired
    private StockRepository stockRepository;

    @Autowired
    private ProductRepository productRepository;

    // This handles the "Stock Update" button click
    @GetMapping("/add/{id}")
    public String showAddStockForm(@PathVariable int id, Model model) {
        Product product = productRepository.findById(id).orElse(null);
        if (product == null) {
            return "redirect:/products";
        }
        Stock stock = new Stock();
        stock.setProduct(product); // Link the stock object to this product
        
        model.addAttribute("stock", stock);
        model.addAttribute("product", product);
        return "add_stock_form"; 
    }

    // This handles the "Save Transaction" button in the form
    @PostMapping("/save")
    public String saveStock(@ModelAttribute("stock") Stock stock) {
        // 1. Save the transaction record
        stockRepository.save(stock);
        
        // 2. Fetch the product and update quantity
        Product product = productRepository.findById(stock.getProduct().getProductId()).get();
        if ("IN".equalsIgnoreCase(stock.getTransactionType())) {
            product.setQuantity(product.getQuantity() + stock.getQuantity());
        } else {
            product.setQuantity(product.getQuantity() - stock.getQuantity());
        }
        
        productRepository.save(product);
        return "redirect:/products";
    }

    @GetMapping("/history/{id}")
    public String viewHistory(@PathVariable int id, Model model) {
        model.addAttribute("history", stockRepository.findByProductProductId(id));
        model.addAttribute("product", productRepository.findById(id).orElse(null));
        return "stock_history";
    }
}