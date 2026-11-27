package com.ogrenci.notdefteri.service;

import com.ogrenci.notdefteri.model.Not;
import com.ogrenci.notdefteri.repository.NotRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotService {

    private final NotRepository notRepository;

    // Spring, NotRepository nesnesini otomatik verir (Dependency Injection)
    public NotService(NotRepository notRepository) {
        this.notRepository = notRepository;
    }

    public List<Not> tumNotlariGetir() {
        return notRepository.findAll();
    }

    public Not notKaydet(Not not) {
        return notRepository.save(not);
    }
}