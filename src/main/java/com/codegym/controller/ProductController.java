package com.codegym.controller;

import com.codegym.model.Cart;
import com.codegym.model.Product;
import com.codegym.service.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.Optional;

@Controller
@SessionAttributes("cart") // chỉ định rằng thuộc tính "cart" sẽ được lưu trữ trong session
public class ProductController {
    @Autowired
    private IProductService productService;

    // tạo đối tượng giỏ hàng(card) lưu vào session để sử dụng trong các request sau.
    @ModelAttribute("cart")
    public Cart setupCart() {
        return new Cart();
    }

    // hiển thị danh sách sản phẩm từ productService để người dùng chọn mua
    @GetMapping("/shop")
    public ModelAndView showShop(){
        ModelAndView modelAndView = new ModelAndView("/shop");
        modelAndView.addObject("products",productService.findAll());
        return modelAndView;
    }

    // thêm sản phẩm vào giỏ hàng dựa trên id sản phẩm và hành động (action) truyền vào.
    @GetMapping("/add/{id}")
    public String addToCart(@PathVariable Long id,
                            @ModelAttribute Cart cart, // dùng trong các phương thức để truy cập giỏ hàng đang lưu trong session
                            @RequestParam("action") String action){
        Optional<Product> product = productService.findById(id);
        if (!product.isPresent()){
            return "/error_404";
        }
        if (action.equals("show")){
            cart.addProduct(product.get());
            return "redirect:/shoping-cart";
        }
        cart.addProduct(product.get());
        return "redirect:/shop";
    }

}
