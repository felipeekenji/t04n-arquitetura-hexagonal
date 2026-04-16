package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.out.persistence.h2.repository;

import com.fag.lucasmartins.arquitetura_software.application.ports.out.persistence.h2.PessoaRepositoryPort;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PessoaBO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.out.persistence.h2.jpa.PessoaJpaRepository;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.out.persistence.h2.mapper.PessoaMapper;
import org.springframework.stereotype.Component;

@Component
public class PessoaRepositoryPortAdapter implements PessoaRepositoryPort {
    private final PessoaJpaRepository jpaRepository;
    private final PessoaMapper mapper;

    public PessoaRepositoryPortAdapter(PessoaJpaRepository jpaRepository, PessoaMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public PessoaBO save(PessoaBO pessoa) {
        var entity = mapper.toEntity(pessoa);
        var savedEntity = jpaRepository.save(entity);
        return mapper.toBO(savedEntity);
    }
}