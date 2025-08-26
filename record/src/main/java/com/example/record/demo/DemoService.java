package com.example.record.demo;

import org.springframework.stereotype.Service;

@Service
public class DemoService {
    private final DemoRepository demoRepository;

    public DemoService(DemoRepository demoRepository) {
        this.demoRepository = demoRepository;
        demoRepository.save(1L, "비행기");
    }

    public String getAlbumName(Long id) {
        return demoRepository.findById(id);
    }
}
