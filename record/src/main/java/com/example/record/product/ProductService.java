package com.example.record.product;
import java.util.List;
import com.example.record.Record;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    @Autowired
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Record getProduct(int id) {
        return productRepository.getProduct(id);
    }

    public List<Record> getProducts() {
        return productRepository.getProducts();
    }

    public Record saveProduct(RecordRegisterDto recordRegisterDto) {
        Record newRecord = recordRegisterDto.toEntity();
        return productRepository.saveProduct(newRecord);
    }

    public PageResponseDto getPageProduct(int pageNum, int offset) {
        return productRepository.getPageProduct(pageNum, offset);
    }
}
