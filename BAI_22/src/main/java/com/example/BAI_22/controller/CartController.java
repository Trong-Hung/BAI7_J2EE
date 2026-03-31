package com.example.BAI_22.controller;

import com.example.BAI_22.model.CartItem;
import com.example.BAI_22.model.Order;
import com.example.BAI_22.model.OrderDetail;
import com.example.BAI_22.model.Product;
import com.example.BAI_22.repository.OrderRepository;
import com.example.BAI_22.service.CartService;
import com.example.BAI_22.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/cart")
public class CartController {

    @Autowired private CartService cartService;
    @Autowired private ProductService productService;
    @Autowired private OrderRepository orderRepository;

    @GetMapping("")
    public String viewCart(Model model) {
        model.addAttribute("cartItems", cartService.getCartItems());
        model.addAttribute("totalAmount", cartService.getAmount());
        return "cart/index";
    }

    @GetMapping("/add/{id}")
    public String add(@PathVariable int id) {
        Product p = productService.get(id);
        if (p != null) {
            CartItem item = new CartItem();
            item.setProductId(p.getId());
            item.setName(p.getName());
            item.setPrice(p.getPrice());
            item.setQuantity(1);
            cartService.add(item);
        }
        return "redirect:/cart";
    }

    @PostMapping("/checkout")
    public String checkout(@RequestParam String customerName, @RequestParam String address, @RequestParam String phone) {
        if (cartService.getCartItems().isEmpty()) return "redirect:/cart";

        Order order = new Order();
        order.setCustomerName(customerName);
        order.setAddress(address);
        order.setPhone(phone);
        order.setTotalAmount(cartService.getAmount());

        List<OrderDetail> details = new ArrayList<>();
        for (CartItem item : cartService.getCartItems()) {
            OrderDetail detail = new OrderDetail();
            detail.setOrder(order);
            detail.setProduct(productService.get(item.getProductId()));
            detail.setQuantity(item.getQuantity());
            detail.setPrice(item.getPrice());
            details.add(detail);
        }
        order.setOrderDetails(details);
        orderRepository.save(order);
        cartService.clear();

        return "redirect:/products";
    }
}