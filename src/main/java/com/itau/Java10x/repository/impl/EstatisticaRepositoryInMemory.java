package com.itau.Java10x.repository.impl;

import com.itau.Java10x.model.Estatistica;
import com.itau.Java10x.model.Transacao;
import com.itau.Java10x.repository.EstatisticaRepository;
import org.springframework.stereotype.Repository;

import java.time.OffsetDateTime;
import java.util.DoubleSummaryStatistics;
import java.util.Queue;

@Repository
public class EstatisticaRepositoryInMemory implements EstatisticaRepository {

    @Override
    public Estatistica listar(Queue<Transacao> transacoes) {
        OffsetDateTime agora = OffsetDateTime.now();
        OffsetDateTime limite = agora.minusSeconds(60);

        DoubleSummaryStatistics statistics = transacoes.stream()
                .filter(transacao ->
                        !transacao.getDataHora().isBefore(limite)
                        && !transacao.getDataHora().isAfter(agora))
                .mapToDouble(transacao -> transacao.getValor().doubleValue())
                .summaryStatistics();

        long count = statistics.getCount();
        double soma = statistics.getSum();
        double media = statistics.getAverage();
        double minimo = count == 0 ? 0 : statistics.getMin();
        double maximo = count == 0 ? 0 : statistics.getMax();

        return new Estatistica(count, soma, media, minimo, maximo);
    }
}
