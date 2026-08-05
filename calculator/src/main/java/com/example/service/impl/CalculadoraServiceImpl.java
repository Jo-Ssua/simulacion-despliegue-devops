package com.example.service.impl;


import org.springframework.stereotype.Service;

import com.example.dto.OperacionRequestDto;
import com.example.dto.OperacionResponseDto;
import com.example.entity.Operacion;
import com.example.mapper.OperacionMapper;
import com.example.repository.OperacionRepository;
import com.example.service.CalculadoraService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class CalculadoraServiceImpl implements CalculadoraService {

    private final OperacionRepository operacionRepository;
    private final OperacionMapper operacionMapper;
    private final long tiempoInicio = System.currentTimeMillis();

    public CalculadoraServiceImpl(OperacionRepository operacionRepository, OperacionMapper operacionMapper) {
        this.operacionRepository = operacionRepository;
        this.operacionMapper = operacionMapper;
    }

    @Override
    public OperacionResponseDto sumar(OperacionRequestDto request) {
        double resultado = request.getA() + request.getB();
        Operacion guardada = operacionRepository.save(new Operacion("Suma", request.getA(), request.getB(), resultado));
        return operacionMapper.toDto(guardada);
    }

    @Override
    public OperacionResponseDto restar(OperacionRequestDto request) {
        double resultado = request.getA() - request.getB();
        Operacion guardada = operacionRepository.save(new Operacion("Resta", request.getA(), request.getB(), resultado));
        return operacionMapper.toDto(guardada);
    }

    @Override
    public OperacionResponseDto multiplicar(OperacionRequestDto request) {
        double resultado = request.getA() * request.getB();
        Operacion guardada = operacionRepository.save(new Operacion("Multiplicacion", request.getA(), request.getB(), resultado));
        return operacionMapper.toDto(guardada);
    }

    @Override
    public OperacionResponseDto dividir(OperacionRequestDto request) {
        if (request.getB() == 0) {
            throw new IllegalArgumentException("Error 400: Bad Request - No se puede dividir entre cero.");
        }
        double resultado = request.getA() / request.getB();
        Operacion guardada = operacionRepository.save(new Operacion("Division", request.getA(), request.getB(), resultado));
        return operacionMapper.toDto(guardada);
    }

    @Override
    public List<OperacionResponseDto> obtenerHistorial() {
        List<Operacion> ultimasOperaciones = operacionRepository.findTop5ByOrderByIdDesc();
        return operacionMapper.toDtoList(ultimasOperaciones);
    }
}