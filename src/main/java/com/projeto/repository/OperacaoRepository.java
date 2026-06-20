package com.projeto.repository;

import com.projeto.model.OperacaoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OperacaoRepository extends JpaRepository<OperacaoEntity, Long> {

    List<OperacaoEntity> findByCarteiraId(Long carteiraId);

}