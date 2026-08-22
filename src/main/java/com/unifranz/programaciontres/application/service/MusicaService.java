package com.unifranz.programaciontres.application.service;

import com.unifranz.programaciontres.application.dto.MusicaDto;
import java.util.List;

public interface MusicaService {
    List<MusicaDto> lstPorGen(String gen);
}