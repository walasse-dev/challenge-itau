package com.itau.Java10x.controller;

import com.itau.Java10x.model.Estatistica;
import com.itau.Java10x.service.EstatisticaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/estatistica")
@RequiredArgsConstructor
public class EstatisticaController {
    private final EstatisticaService estatisticaService;

    @GetMapping
    public ResponseEntity<Estatistica> listar() {
        return ResponseEntity.ok(estatisticaService.listar());
    }
}
