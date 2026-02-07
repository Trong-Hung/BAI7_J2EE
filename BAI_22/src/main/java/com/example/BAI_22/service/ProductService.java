package com.example.BAI_22.service;

import com.example.BAI_22.model.Product;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.Optional;

@Service
public class ProductService {
    // List giả lập database
    private List<Product> listProduct = new ArrayList<>();

    // 1. Lấy danh sách tất cả sản phẩm
    public List<Product> getAll() {
        return listProduct;
    }

    // 2. Thêm mới sản phẩm (Tự động tăng ID)
    public void add(Product newProduct) {
        int newId = 1;
        if (!listProduct.isEmpty()) {
            // Lấy ID của sản phẩm cuối cùng + 1
            newId = listProduct.get(listProduct.size() - 1).getId() + 1;
        }
        newProduct.setId(newId);
        listProduct.add(newProduct);
    }

    // 3. Lấy sản phẩm theo ID (Dùng cho Edit/Delete)
    public Product get(int id) {
        return listProduct.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }

    // 4. Cập nhật sản phẩm
    public void update(Product editProduct) {
        Product currentProduct = get(editProduct.getId());
        if (currentProduct != null) {
            // Cập nhật thông tin cơ bản
            currentProduct.setName(editProduct.getName());
            currentProduct.setPrice(editProduct.getPrice());
            currentProduct.setCategory(editProduct.getCategory());

            // LOGIC QUAN TRỌNG:
            // Chỉ cập nhật ảnh nếu người dùng có upload ảnh mới (tên file không null)
            // Nếu không chọn ảnh mới thì giữ nguyên ảnh cũ
            if (editProduct.getImage() != null && !editProduct.getImage().isEmpty()) {
                currentProduct.setImage(editProduct.getImage());
            }
        }
    }

    // 5. Xóa sản phẩm theo ID
    public void deleteById(int id) {
        listProduct.removeIf(p -> p.getId() == id);
    }

    // Xử lý lưu ảnh (Phiên bản AN TOÀN: Bỏ tên tiếng Việt, dùng đường dẫn Tuyệt Đối)
    public void updateImage(Product newProduct, MultipartFile imageProduct) {
        if (!imageProduct.isEmpty()) {
            try {
                // --- 1. ĐƯỜNG DẪN TUYỆT ĐỐI (Dùng đường dẫn cứng trên máy bạn để chắc chắn lưu được) ---
                // Bạn kiểm tra lại xem đúng username "trong" và thư mục "Downloads" không nhé
                String absoluteSrcPath = "C:\\Users\\trong\\Downloads\\BAI_22\\BAI_22\\src\\main\\resources\\static\\images";
                String absoluteTargetPath = "C:\\Users\\trong\\Downloads\\BAI_22\\BAI_22\\target\\classes\\static\\images";

                Path dirSrc = Paths.get(absoluteSrcPath);
                Path dirTarget = Paths.get(absoluteTargetPath);

                if (!Files.exists(dirSrc)) Files.createDirectories(dirSrc);
                if (!Files.exists(dirTarget)) Files.createDirectories(dirTarget);

                // --- 2. XỬ LÝ TÊN FILE (QUAN TRỌNG) ---
                // Lấy đuôi file (ví dụ: .jpg, .png)
                String originalName = imageProduct.getOriginalFilename();
                String extension = "";
                if (originalName != null && originalName.contains(".")) {
                    extension = originalName.substring(originalName.lastIndexOf("."));
                }

                // Tên mới chỉ gồm mã số + đuôi file (Ví dụ: 123e4567.jpg) -> KHÔNG CÒN TIẾNG VIỆT
                String newFileName = UUID.randomUUID().toString() + extension;

                // --- 3. LƯU FILE ---
                // Lưu vào SRC
                Path pathSrc = dirSrc.resolve(newFileName);
                imageProduct.transferTo(pathSrc.toFile());

                // Copy sang TARGET (để web hiện ngay)
                Path pathTarget = dirTarget.resolve(newFileName);
                Files.copy(pathSrc, pathTarget, StandardCopyOption.REPLACE_EXISTING);

                // Lưu tên file mới vào Product
                newProduct.setImage(newFileName);

                System.out.println("✅ ĐÃ LƯU ẢNH THÀNH CÔNG: " + newFileName);

            } catch (IOException e) {
                e.printStackTrace();
                System.out.println("❌ LỖI: " + e.getMessage());
            }
        }
    }
}