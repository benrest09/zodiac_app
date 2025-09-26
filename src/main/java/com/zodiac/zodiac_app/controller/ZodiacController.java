package com.zodiac.zodiac_app.controller;

import com.zodiac.zodiac_app.model.Zodiac;
import com.zodiac.zodiac_app.repository.ZodiacRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/zodiacs")
public class ZodiacController {

    private final ZodiacRepository zodiacRepository;

    public ZodiacController(ZodiacRepository zodiacRepository) {
        this.zodiacRepository = zodiacRepository;
    }

    @GetMapping
    public List<Zodiac> getAll() {
        return zodiacRepository.findAll();
    }


    @GetMapping("/{id}")
    public Zodiac getById(@PathVariable Long id) {
        return zodiacRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Zodiac not found"));
    }


    @PostMapping
    public Zodiac create(@RequestBody Zodiac zodiac) {
        return zodiacRepository.save(zodiac);
    }


    @PutMapping("/{id}")
    public Zodiac update(@PathVariable Long id, @RequestBody Zodiac zodiac) {
        Zodiac existing = zodiacRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Zodiac not found"));

        existing.setNama(zodiac.getNama());
        existing.setStartDate(zodiac.getStartDate());
        existing.setEndDate(zodiac.getEndDate());
        existing.setKabarBaik(zodiac.getKabarBaik());
        existing.setKabarBuruk(zodiac.getKabarBuruk());

        return zodiacRepository.save(existing);
    }


    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        zodiacRepository.deleteById(id);
    }
}
