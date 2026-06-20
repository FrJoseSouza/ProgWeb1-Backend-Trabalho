package com.projeto.service;

import com.projeto.dto.UsuarioDTO;
import com.projeto.model.UsuarioEntity;
import com.projeto.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository repository;

    public UsuarioEntity cadastrar(UsuarioDTO dto) {

        if (repository.existsByEmail(dto.email())) {
            throw new RuntimeException("Já existe um usuário com este email");
        }

        UsuarioEntity usuario = new UsuarioEntity();

        usuario.setNome(dto.nome());
        usuario.setEmail(dto.email());

        return repository.save(usuario);
    }

    public UsuarioEntity atualizar(Long id, UsuarioDTO dto) {

        UsuarioEntity usuario = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Usuário não encontrado"));

        usuario.setNome(dto.nome());
        usuario.setEmail(dto.email());

        return repository.save(usuario);
    }
}