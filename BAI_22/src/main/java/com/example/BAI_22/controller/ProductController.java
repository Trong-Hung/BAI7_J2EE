package com.example.BAI_22.controller;

import com.example.BAI_22.model.Product;
import com.example.BAI_22.service.CategoryService;
import com.example.BAI_22.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;
    @Autowired
    private CategoryService categoryService;

    @GetMapping("")
    public String index(Model model) {
        model.addAttribute("listproduct", productService.getAll());
        return "product/products";
    }

    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("categories", categoryService.getAll());
        return "product/create";
    }

    @PostMapping("/create")
    public String create(@Valid Product newProduct,
                         BindingResult result,
                         @RequestParam("imageProduct") MultipartFile imageProduct,
                         Model model) {
        if (result.hasErrors()) {
            model.addAttribute("categories", categoryService.getAll());
            return "product/create";
        }

        // BƯỚC 1: Xử lý ảnh trước để lấy tên file gán vào newProduct
        productService.updateImage(newProduct, imageProduct);

        // BƯỚC 2: Sau khi có tên ảnh mới lưu vào Database
        productService.add(newProduct);

        return "redirect:/products";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable int id, Model model) {
        Product product = productService.get(id);
        if (product == null) {
            return "redirect:/products";
        }
        model.addAttribute("product", product);
        model.addAttribute("categories", categoryService.getAll());
        return "product/edit";
    }

    @PostMapping("/edit")
    public String editProduct(@Valid Product editProduct,
                              BindingResult result,
                              @RequestParam("imageProduct") MultipartFile imageProduct,
                              Model model) {
        if (result.hasErrors()) {
            model.addAttribute("categories", categoryService.getAll());
            return "product/edit";
        }

        // BƯỚC 1: Lấy thông tin cũ để giữ lại tên ảnh cũ nếu không chọn ảnh mới
        Product existingProduct = productService.get(editProduct.getId());
        if (imageProduct.isEmpty()) {
            editProduct.setImage(existingProduct.getImage());
        } else {
            productService.updateImage(editProduct, imageProduct);
        }

        // BƯỚC 2: Cập nhật Database
        productService.update(editProduct);
        return "redirect:/products";
    }

    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable int id) {
        productService.deleteById(id);
        return "redirect:/products";
    }
}