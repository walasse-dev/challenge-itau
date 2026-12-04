package com.itau.Java10x.controller;

import com.itau.Java10x.DTO.TransacaoRequest;
import com.itau.Java10x.model.Transacao;
import com.itau.Java10x.service.TransacaoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import java.util.Queue;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/transacao")
@RequiredArgsConstructor
public class TransacaoController {

    private final TransacaoService transacaoService;

    @PostMapping
    public ResponseEntity<Void> criar(@Valid @RequestBody TransacaoRequest transacaoRequest) {
        transacaoService.validarTransacao(transacaoRequest);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping
    public ResponseEntity<Queue<Transacao>> listar() {
        return ResponseEntity.ok(transacaoService.listarTransacoes());
    }

    @DeleteMapping
    public ResponseEntity<Void> delete() {
        transacaoService.deletarTransacoes();
        return ResponseEntity.ok().build();
    }
}
