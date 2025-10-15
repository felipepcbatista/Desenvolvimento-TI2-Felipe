package com.duzepesqueiro.application.controller;

import com.duzepesqueiro.application.controller.dto.LoginRequestDTO;
import com.duzepesqueiro.application.controller.dto.LoginResponseDTO;
import com.duzepesqueiro.application.security.JwtTokenProvider;
import com.duzepesqueiro.domain.cliente.dto.ClienteDTO;
import com.duzepesqueiro.domain.cliente.service.ClienteService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final ClienteService clienteService;
    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider jwtTokenProvider;

    public AuthController(ClienteService clienteService,
            AuthenticationManager authenticationManager,
            JwtTokenProvider jwtTokenProvider) {
        this.clienteService = clienteService;
        this.authenticationManager = authenticationManager;
        this.jwtTokenProvider = jwtTokenProvider;
    }

    @PostMapping("/cadastro")
    public ResponseEntity<ClienteDTO> cadastrar(@RequestBody ClienteDTO clienteDTO) {
        ClienteDTO created = clienteService.registrarNovoCliente(clienteDTO);
        return ResponseEntity.status(201).body(created);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO request) {
        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getSenha()));
        UserDetails userDetails = (UserDetails) auth.getPrincipal();
        String token = jwtTokenProvider.generateToken(userDetails);
        return ResponseEntity.ok(new LoginResponseDTO(token));
    }
}
