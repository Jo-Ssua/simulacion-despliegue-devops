package com.example.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.dto.OperacionRequestDto;
import com.example.dto.OperacionResponseDto;
import com.example.service.CalculadoraService;

import java.time.Instant;
import java.util.Collections;
import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
public class CalculadoraController {

    private final CalculadoraService calculadoraService;

    public CalculadoraController(CalculadoraService calculadoraService) {
        this.calculadoraService = calculadoraService;
    }

    @PostMapping("/sumar")
    public ResponseEntity<OperacionResponseDto> sumar(@RequestBody OperacionRequestDto request) {
        return ResponseEntity.ok(calculadoraService.sumar(request));
    }

    @PostMapping("/restar")
    public ResponseEntity<OperacionResponseDto> restar(@RequestBody OperacionRequestDto request) {
        return ResponseEntity.ok(calculadoraService.restar(request));
    }

    @PostMapping("/multiplicar")
    public ResponseEntity<OperacionResponseDto> multiplicar(@RequestBody OperacionRequestDto request) {
        return ResponseEntity.ok(calculadoraService.multiplicar(request));
    }

    @PostMapping("/dividir")
    public ResponseEntity<?> dividir(@RequestBody OperacionRequestDto request) {
        try {
            return ResponseEntity.ok(calculadoraService.dividir(request));
        } catch (IllegalArgumentException e) {
            System.err.println("[" + Instant.now() + "] INTENTO DE DIVISIÓN POR CERO RECHAZADO.");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Collections.singletonMap("error", e.getMessage()));
        }
    }

    @GetMapping("/historial")
    public ResponseEntity<List<OperacionResponseDto>> obtenerHistorial() {
        return ResponseEntity.ok(calculadoraService.obtenerHistorial());
    }
}