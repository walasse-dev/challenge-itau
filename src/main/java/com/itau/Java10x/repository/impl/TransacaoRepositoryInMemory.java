package com.itau.Java10x.repository.impl;

import com.itau.Java10x.model.Transacao;
import com.itau.Java10x.repository.TransacaoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

@Repository
@RequiredArgsConstructor
public class TransacaoRepositoryInMemory implements TransacaoRepository {
    private final Queue<Transacao> transacoes = new ConcurrentLinkedQueue<>();

    @Override
    public void salvar(Transacao transacao) {
        transacoes.add(transacao);
    }

    @Override
    public Queue<Transacao> listar() {
        return transacoes;
    }

    @Override
    public void deletar() {
        transacoes.clear();
    }
}
