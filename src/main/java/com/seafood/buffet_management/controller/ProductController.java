package com.seafood.buffet_management.controller;

import com.seafood.buffet_management.entity.Product;
import com.seafood.buffet_management.repository.ProductRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping
    // Hàm này xử lý việc lấy dữ liệu sản phẩm rồi trả về trang giao diện HTML
    public String listProducts(@RequestParam(required = false) String keyword, Model model) {
        if (keyword != null && !keyword.trim().isEmpty()) {
            // Gọi chính xác hàm tìm kiếm nâng cao từ Repository
            model.addAttribute("products",
                    productRepository.findByNameContainingIgnoreCaseOrTypeContainingIgnoreCase(keyword, keyword));
        } else {
            model.addAttribute("products", productRepository.findAll());
        }

        // Gửi keyword sang trang HTML > giữ lại nội dung đã tìm kiếm trong ô search
        model.addAttribute("keyword", keyword);
        return "products/list"; // trả về file giao diện: templates/products/list.html
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        Product product = new Product();
        model.addAttribute("product", product); // Đưa product sang file HTML với tên là "product"
        return "products/form";
    }

    @PostMapping("/save")
    // @ModelAttribute: tự động lấy dữ liệu từ form và gán vào đối tượng Product
    // @Valid: nếu form nhập sai hoặc bỏ trống > result chứa kết quả kiểm tra lỗi
    public String saveProduct(@Valid @ModelAttribute("product") Product product,
                              BindingResult result) {
        if (result.hasErrors()) {
            return "products/form"; // Nếu form có lỗi, quay lại trang form để hiển thị lỗi
        }

        productRepository.save(product);    // Lưu sản phẩm vào database
        return "redirect:/products";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sản phẩm"));

        model.addAttribute("product", product);
        return "products/form";
    }

    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable Long id) {
        productRepository.deleteById(id);
        return "redirect:/products";
    }
}