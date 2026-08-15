package com.unifranz.programaciontres.application.service.Impl;

import com.unifranz.programaciontres.application.service.cambio;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class cambioimpl implements cambio {

    @Override
    public Map<String, Object> convertirdolaresaBolivianos(double mDolares, double tCambio) {
        double mBolivianos = mDolares * tCambio;

        Map<String, Object> salida = new HashMap<>();
        salida.put("monto en Dolares", montoDolares);
        salida.put("tipo de Cambio", tipoCambio);
        salida.put("monto en Bolivianos", montoBolivianos);

        return salida;
    }
}