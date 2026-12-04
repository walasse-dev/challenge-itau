package com.itau.Java10x.service;

import com.itau.Java10x.model.Estatistica;
import com.itau.Java10x.repository.TransacaoRepository;
import com.itau.Java10x.repository.impl.EstatisticaRepositoryInMemory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EstatisticaService {
    private final EstatisticaRepositoryInMemory estatisticaRepositoryInMemory;
    private final TransacaoRepository transacaoRepository;

    public Estatistica listar() {
        return estatisticaRepositoryInMemory.listar(transacaoRepository.listar());
    }
}
