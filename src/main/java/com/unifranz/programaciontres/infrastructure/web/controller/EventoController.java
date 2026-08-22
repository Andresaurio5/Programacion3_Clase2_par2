package com.unifranz.programaciontres.infrastructure.web.controller;

import com.unifranz.programaciontres.application.dto.MusicaDto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/eventos")
public class EventoController {

    @GetMapping("/usuario")
    public MusicaDto obtenerUsuario() {
        return new MusicaDto(1L, "Carlos", "carlos@example.com");
    }
}
