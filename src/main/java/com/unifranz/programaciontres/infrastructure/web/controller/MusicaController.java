package com.unifranz.programaciontres.infrastructure.web.controller;

import com.unifranz.programaciontres.application.dto.MusicaDto;
import com.unifranz.programaciontres.application.service.MusicaService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/musica")
@RequiredArgsConstructor
public class MusicaController {

    private final MusicaService musSrv;

    @GetMapping("/genero/{gen}")
    public List<MusicaDto> lstPorGen(@PathVariable String gen) {
        return musSrv.lstPorGen(gen);
    }
}
