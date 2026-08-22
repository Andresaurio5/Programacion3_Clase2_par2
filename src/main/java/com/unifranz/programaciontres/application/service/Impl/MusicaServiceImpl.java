package com.unifranz.programaciontres.application.service.Impl;

import com.unifranz.programaciontres.application.dto.MusicaDto;
import com.unifranz.programaciontres.application.service.MusicaService;
import com.unifranz.programaciontres.domain.Musica;
import com.unifranz.programaciontres.infrastructure.persistence.MusicaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MusicaServiceImpl implements MusicaService {

    private final MusicaRepository musRepo;

    @Override
    public List<MusicaDto> lstPorGen(String gen) {
        List<Musica> entidades = musRepo.findByGenIgnoreCase(gen);
        List<MusicaDto> res = new ArrayList<>();

        for (Musica m : entidades) {
            res.add(new MusicaDto(m.getId(), m.getTit(), m.getArt(), m.getGen()));
        }
        return res;
    }
}
