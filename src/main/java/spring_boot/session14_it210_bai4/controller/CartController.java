package spring_boot.session14_it210_bai4.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import spring_boot.session14_it210_bai4.service.CartService;

@Controller
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService cartService;
    @GetMapping
    public String showCart(Model model) {
        model.addAttribute("productId", 1L);
        return "cartView";
    }
    @PostMapping("/checkout")
    public String handleCheckout(@RequestParam("productId") Long productId,
                                 @RequestParam("quantity") Integer quantity,
                                 Model model) {
        try {
            cartService.reserveProduct(productId, quantity);
            model.addAttribute("status", "success");
            model.addAttribute("message", "Đã giữ hàng thành công! Bạn có 15 phút để hoàn tất thanh toán trước khi hàng được trả lại kho.");
            model.addAttribute("orderInfo", "Sản phẩm ID: " + productId + " | Số lượng: " + quantity);

        } catch (Exception e) {
            model.addAttribute("status", "error");
            model.addAttribute("message", "Checkout thất bại: " + e.getMessage());
        }

        return "cartResult";
    }
}