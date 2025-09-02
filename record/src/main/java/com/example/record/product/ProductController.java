package com.example.record.product;
import com.example.record.utils.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.example.record.Record;

import java.util.List;
import java.util.NoSuchElementException;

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
        if (record == null)
            throw new NoSuchProductException("개별 조회 실패");
        return ApiResponse.success(record);
    }

    @ExceptionHandler(NoSuchProductException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ApiResponse<Record> handleNoSuchProductException(NoSuchProductException e) {
        return ApiResponse.fail(e.getMessage());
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