package com.itau.Java10x.service;

import com.itau.Java10x.DTO.TransacaoRequest;
import com.itau.Java10x.Exception.TransacaoException;
import com.itau.Java10x.model.Transacao;
import com.itau.Java10x.repository.impl.TransacaoRepositoryInMemory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.Queue;

@Service
@RequiredArgsConstructor
public class TransacaoService {

    private final TransacaoRepositoryInMemory transacaoRepositoryInMemory;

    public void validarTransacao(TransacaoRequest dto) {
        if (dto.getDataHora().isAfter(OffsetDateTime.now())) {
            throw new TransacaoException("Uma transação não pode ocorrer no futuro.");
        }

        if (dto.getValor().compareTo(BigDecimal.ZERO) < 0) {
            throw new TransacaoException("Uma transação não pode ter valo negativo.");
        }

        transacaoRepositoryInMemory.salvar(new Transacao(dto.getValor(), dto.getDataHora()));
    }

    public Queue<Transacao> listarTransacoes() {
        return transacaoRepositoryInMemory.listar();
    }

    public void deletarTransacoes() {
        transacaoRepositoryInMemory.deletar();
    }
}
