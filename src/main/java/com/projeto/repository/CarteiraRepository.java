package com.projeto.repository;

import com.projeto.model.CarteiraEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CarteiraRepository extends JpaRepository<CarteiraEntity, Long> {

    List<CarteiraEntity> findByUsuarioId(Long usuarioId);

}