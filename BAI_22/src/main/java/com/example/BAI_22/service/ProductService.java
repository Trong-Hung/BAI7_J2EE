package com.example.BAI_22.service;

import com.example.BAI_22.model.Product;
import com.example.BAI_22.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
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

    public List<Product> getAll() {
        return productRepository.findAll();
    }

    public void add(Product newProduct) {
        productRepository.save(newProduct);
    }

    public Product get(int id) {
        return productRepository.findById(id).orElse(null);
    }

    public void update(Product editProduct) {
        productRepository.save(editProduct);
    }

    public void deleteById(int id) {
        productRepository.deleteById(id);
    }

    // HÀM LƯU ẢNH: Đã sửa dùng đường dẫn tuyệt đối để tránh lỗi 404
    public void updateImage(Product product, MultipartFile imageProduct) {
        if (imageProduct != null && !imageProduct.isEmpty()) {
            try {
                // Sửa đường dẫn tuyệt đối trỏ thẳng vào folder máy bạn
                String absoluteSrcPath = "C:\\Users\\trong\\Downloads\\BAI_22\\BAI_22\\src\\main\\resources\\static\\images";
                String absoluteTargetPath = "C:\\Users\\trong\\Downloads\\BAI_22\\BAI_22\\target\\classes\\static\\images";

                Path dirSrc = Paths.get(absoluteSrcPath);
                Path dirTarget = Paths.get(absoluteTargetPath);

                if (!Files.exists(dirSrc)) Files.createDirectories(dirSrc);
                if (!Files.exists(dirTarget)) Files.createDirectories(dirTarget);

                // Tạo tên file ngẫu nhiên để không bị lỗi tiếng Việt có dấu
                String originalName = imageProduct.getOriginalFilename();
                String extension = originalName != null && originalName.contains(".")
                        ? originalName.substring(originalName.lastIndexOf(".")) : ".png";
                String newFileName = UUID.randomUUID().toString() + extension;

                // Lưu vào src
                Path pathSrc = dirSrc.resolve(newFileName);
                imageProduct.transferTo(pathSrc.toFile());

                // Copy sang target để hiển thị ngay
                Path pathTarget = dirTarget.resolve(newFileName);
                Files.copy(pathSrc, pathTarget, StandardCopyOption.REPLACE_EXISTING);

                // QUAN TRỌNG: Gán tên file vào đối tượng Product
                product.setImage(newFileName);

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}