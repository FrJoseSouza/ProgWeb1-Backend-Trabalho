package com.projeto.service;

import com.projeto.dto.OperacaoDTO;
import com.projeto.model.CarteiraEntity;
import com.projeto.model.OperacaoEntity;
import com.projeto.repository.CarteiraRepository;
import com.projeto.repository.OperacaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OperacaoService {

    @Autowired
    private OperacaoRepository operacaoRepository;

    @Autowired
    private CarteiraRepository carteiraRepository;

    public OperacaoEntity cadastrar(OperacaoDTO dto) {

        CarteiraEntity carteira = carteiraRepository
                .findById(dto.carteiraId())
                .orElseThrow(() ->
                        new RuntimeException("Carteira não encontrada"));

        OperacaoEntity operacao = new OperacaoEntity();

        operacao.setTicker(dto.ticker().toUpperCase());
        operacao.setTipoOperacao(dto.tipoOperacao().toUpperCase());
        operacao.setQuantidade(dto.quantidade());
        operacao.setPrecoUnitario(dto.precoUnitario());
        operacao.setDataOperacao(dto.dataOperacao());
        operacao.setCarteira(carteira);

        return operacaoRepository.save(operacao);
    }

    public OperacaoEntity atualizar(Long id, OperacaoDTO dto) {

        OperacaoEntity operacao = operacaoRepository
                .findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Operação não encontrada"));

        CarteiraEntity carteira = carteiraRepository
                .findById(dto.carteiraId())
                .orElseThrow(() ->
                        new RuntimeException("Carteira não encontrada"));

        operacao.setTicker(dto.ticker().toUpperCase());
        operacao.setTipoOperacao(dto.tipoOperacao().toUpperCase());
        operacao.setQuantidade(dto.quantidade());
        operacao.setPrecoUnitario(dto.precoUnitario());
        operacao.setDataOperacao(dto.dataOperacao());
        operacao.setCarteira(carteira);

        return operacaoRepository.save(operacao);
    }
}