package com.unifranz.programaciontres.application.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MusicaDto {
    private Long id;
    private String tit;
    private String art;
    private String gen;
}