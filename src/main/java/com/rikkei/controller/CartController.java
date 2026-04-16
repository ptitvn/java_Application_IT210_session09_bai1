package com.rikkei.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
public class CartController {

    @PostMapping("/add-to-cart")
    public String addToCart(@RequestParam("productId") String productId, HttpSession session) {
        List<String> cart = (List<String>) session.getAttribute("myCart");
        if (cart == null) {
            cart = new ArrayList<>();
        }
        cart.add(productId);
        session.setAttribute("myCart", cart);
        return "redirect:/checkout";
    }

    @GetMapping("/checkout")
    public String viewCheckout(HttpSession session, Model model) {
        List<String> cart = (List<String>) session.getAttribute("myCart");
        if (cart == null || cart.isEmpty()) {
            model.addAttribute("message", "Giỏ hàng của bạn đang trống!");
        } else {
            model.addAttribute("message", "Bạn có " + cart.size() + " sản phẩm.");
            model.addAttribute("cartItems", cart);
        }
        return "checkout-page";
    }

    @GetMapping("/products")
    public String viewProducts() {
        return "product-list";
    }
}
