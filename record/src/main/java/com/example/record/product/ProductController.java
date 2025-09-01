package com.example.record.product;
import com.example.record.utils.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.record.Record;

import java.util.List;

@RestController
public class ProductController {
    private final ProductService productService;

    @Autowired
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/products/{id}")
    public ApiResponse<Record> getProduct(@PathVariable("id") int id) {
        Record record = productService.getProduct(id);

//        if (record == null) {
//            return ApiResponse<Record>
//        }
        return new ApiResponse<Record>(true, record, null);
    }

    @GetMapping("/products/all")
    public List<Record> getProducts() {
        return productService.getProducts();
    }

    @PostMapping("/products")
    public Record registerProduct(@RequestBody RecordRegisterDto recordRegisterDto) { // @RequestParam("name") String productName) {
        return productService.saveProduct(recordRegisterDto);
    }

    @GetMapping("/products")
    public PageResponseDto getPageProduct(@RequestParam("pageNum") int pageNum, @RequestParam("offset") int offset) {
        return productService.getPageProduct(pageNum, offset);
    }
}