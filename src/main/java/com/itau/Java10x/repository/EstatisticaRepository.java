package com.itau.Java10x.repository;

import com.itau.Java10x.model.Estatistica;
import com.itau.Java10x.model.Transacao;

import java.util.Queue;

public interface EstatisticaRepository {
    Estatistica listar(Queue<Transacao> transacoes);
}
