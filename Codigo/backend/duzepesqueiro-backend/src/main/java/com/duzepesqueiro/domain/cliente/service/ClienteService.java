package com.duzepesqueiro.domain.cliente.service;

import com.duzepesqueiro.application.exception.BusinessException;
import com.duzepesqueiro.domain.cliente.dto.ClienteDTO;
import com.duzepesqueiro.domain.cliente.model.Cliente;
import com.duzepesqueiro.domain.cliente.repository.ClienteRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.ZonedDateTime;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;
    private final PasswordEncoder passwordEncoder;

    public ClienteService(ClienteRepository clienteRepository, PasswordEncoder passwordEncoder) {
        this.clienteRepository = clienteRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public ClienteDTO registrarNovoCliente(ClienteDTO dto) {
        if (clienteRepository.existsByEmail(dto.getEmail())) {
            throw new BusinessException("Este e-mail já está cadastrado.");
        }

        Cliente c = new Cliente();
        c.setNome(dto.getNome());
        c.setEmail(dto.getEmail());
        c.setSenha(passwordEncoder.encode(dto.getSenha()));
        c.setDataCadastro(ZonedDateTime.now());

        Cliente saved = clienteRepository.save(c);

        ClienteDTO out = new ClienteDTO();
        out.setId(saved.getId());
        out.setNome(saved.getNome());
        out.setEmail(saved.getEmail());
        out.setDataCadastro(saved.getDataCadastro());
        return out; // senha não é retornada
    }
}
