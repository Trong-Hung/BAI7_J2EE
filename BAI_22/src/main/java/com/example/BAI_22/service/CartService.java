package com.example.BAI_22.service;

import com.example.BAI_22.model.CartItem;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@Service
@SessionScope // Đảm bảo mỗi user truy cập web có 1 giỏ hàng riêng biệt
public class CartService {
    private Map<Integer, CartItem> map = new HashMap<>();

    public void add(CartItem item) {
        CartItem existedItem = map.get(item.getProductId());
        if (existedItem != null) {
            existedItem.setQuantity(item.getQuantity() + existedItem.getQuantity());
        } else {
            map.put(item.getProductId(), item);
        }
    }

    public Collection<CartItem> getCartItems() {
        return map.values();
    }

    public void clear() {
        map.clear();
    }

    public long getAmount() {
        return map.values().stream().mapToLong(CartItem::getSubTotal).sum();
    }
}