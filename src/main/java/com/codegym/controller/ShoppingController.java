package com.codegym.controller;

import com.codegym.model.Cart;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class ShoppingController {
    // tạo một đối tượng Cart mặc định nếu chưa có session. đảm bảo người dùng luôn có giỏ hàng khi truy cập hệ thông
    @ModelAttribute("cart")
    public Cart setupCart() {
        return new Cart();
    }

    // hiển thị giao diện giỏ hàng từ session và đưa vào model để hiển thị các sản phẩm đã thêm.
    @GetMapping("/shopping-cart")
    public ModelAndView showCart(@SessionAttribute("cart") Cart cart) {
        ModelAndView modelAndView = new ModelAndView("/cart");
        modelAndView.addObject("cart", cart);
        return modelAndView;
    }
}
