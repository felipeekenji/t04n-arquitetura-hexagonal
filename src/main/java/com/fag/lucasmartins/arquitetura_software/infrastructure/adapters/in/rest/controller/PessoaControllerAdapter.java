package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.rest.controller;

import com.fag.lucasmartins.arquitetura_software.application.ports.in.service.PessoaServicePort;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.rest.dto.PessoaRequestDTO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.rest.dto.PessoaResponseDTO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.rest.mapper.PessoaDTOMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/pessoas")
public class PessoaControllerAdapter {
    private final PessoaServicePort service;
    private final PessoaDTOMapper mapper;

    public PessoaControllerAdapter(PessoaServicePort service, PessoaDTOMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @PostMapping
    public ResponseEntity<PessoaResponseDTO> create(@RequestBody PessoaRequestDTO dto) {
        var bo = mapper.toBO(dto);
        var savedBo = service.criarPessoa(bo);
        return ResponseEntity.ok(mapper.toResponseDTO(savedBo));
    }
}