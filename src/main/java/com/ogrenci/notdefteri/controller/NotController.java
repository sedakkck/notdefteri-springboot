package com.ogrenci.notdefteri.controller;

import com.ogrenci.notdefteri.model.Not;
import com.ogrenci.notdefteri.service.NotService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notlar")
public class NotController {

    private final NotService notService;

    public NotController(NotService notService) {
        this.notService = notService;
    }

    @GetMapping
    public List<Not> listele() {
        return notService.tumNotlariGetir();
    }

    @PostMapping
    public Not ekle(@RequestBody Not not) {
        return notService.notKaydet(not);
    }
}