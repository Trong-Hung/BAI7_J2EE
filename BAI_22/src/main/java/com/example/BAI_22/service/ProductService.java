package com.example.BAI_22.service;

import com.example.BAI_22.model.Product;
import com.example.BAI_22.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import java.util.UUID;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public List<Product> getAll() { return productRepository.findAll(); }
    public void add(Product newProduct) { productRepository.save(newProduct); }
    public Product get(int id) { return productRepository.findById(id).orElse(null); }
    public void update(Product editProduct) { productRepository.save(editProduct); }
    public void deleteById(int id) { productRepository.deleteById(id); }

    // Tính năng Phân trang + Sắp xếp + Tìm kiếm
    public Page<Product> getProductsWithPagingAndSorting(String keyword, int categoryId, int pageNo, String sortField, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase(Sort.Direction.ASC.name()) ? Sort.by(sortField).ascending() : Sort.by(sortField).descending();
        Pageable pageable = PageRequest.of(pageNo - 1, 5, sort); // 5 sản phẩm / 1 trang
        return productRepository.searchAndFilter(keyword != null ? keyword : "", categoryId, pageable);
    }

    public void updateImage(Product product, MultipartFile imageProduct) {
        if (imageProduct != null && !imageProduct.isEmpty()) {
            try {
                String absoluteSrcPath = "C:\\Users\\trong\\Downloads\\BAI_22\\BAI_22\\src\\main\\resources\\static\\images";
                String absoluteTargetPath = "C:\\Users\\trong\\Downloads\\BAI_22\\BAI_22\\target\\classes\\static\\images";
                Path dirSrc = Paths.get(absoluteSrcPath);
                Path dirTarget = Paths.get(absoluteTargetPath);

                if (!Files.exists(dirSrc)) Files.createDirectories(dirSrc);
                if (!Files.exists(dirTarget)) Files.createDirectories(dirTarget);

                String originalName = imageProduct.getOriginalFilename();
                String extension = originalName != null && originalName.contains(".") ? originalName.substring(originalName.lastIndexOf(".")) : ".png";
                String newFileName = UUID.randomUUID().toString() + extension;

                Path pathSrc = dirSrc.resolve(newFileName);
                imageProduct.transferTo(pathSrc.toFile());
                Files.copy(pathSrc, dirTarget.resolve(newFileName), StandardCopyOption.REPLACE_EXISTING);

                product.setImage(newFileName);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}