package com.projeto.service;

import com.projeto.dto.CarteiraDTO;
import com.projeto.model.CarteiraEntity;
import com.projeto.model.UsuarioEntity;
import com.projeto.repository.CarteiraRepository;
import com.projeto.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CarteiraService {

    @Autowired
    private CarteiraRepository carteiraRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    public CarteiraEntity cadastrar(CarteiraDTO dto) {

        UsuarioEntity usuario = usuarioRepository
                .findById(dto.usuarioId())
                .orElseThrow(() ->
                        new RuntimeException("Usuário não encontrado"));

        CarteiraEntity carteira = new CarteiraEntity();

        carteira.setNome(dto.nome());
        carteira.setDescricao(dto.descricao());
        carteira.setUsuario(usuario);

        return carteiraRepository.save(carteira);
    }

    public CarteiraEntity atualizar(Long id, CarteiraDTO dto) {

        CarteiraEntity carteira = carteiraRepository
                .findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Carteira não encontrada"));

        UsuarioEntity usuario = usuarioRepository
                .findById(dto.usuarioId())
                .orElseThrow(() ->
                        new RuntimeException("Usuário não encontrado"));

        carteira.setNome(dto.nome());
        carteira.setDescricao(dto.descricao());
        carteira.setUsuario(usuario);

        return carteiraRepository.save(carteira);
    }
}