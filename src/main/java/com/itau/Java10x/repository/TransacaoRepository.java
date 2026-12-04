package com.itau.Java10x.repository;

import java.util.Queue;

import com.itau.Java10x.model.Transacao;

public interface TransacaoRepository {
    void salvar(Transacao transacao);
    void deletar();
    Queue<Transacao> listar();
}
