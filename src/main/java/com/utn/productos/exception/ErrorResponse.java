package com.utn.productos.exception;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ErrorResponse {
    private LocalDateTime timestamp;
    private int status;
    private String mensaje;
    private String ruta;

    public ErrorResponse(int status, String mensaje, String ruta) {
        this.timestamp = LocalDateTime.now();
        this.status = status;
        this.mensaje = mensaje;
        this.ruta = ruta;
    }

}
