package com.sena.inventario.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.LocalDateTime;

/**
 * Envelope estándar para todas las respuestas de la API REST.
 * @author SENA Aprendiz
 * @version 1.0.0
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {

    private Boolean success;
    private String mensaje;
    private T data;
    private LocalDateTime timestamp;

    public ApiResponse() {}

    public ApiResponse(Boolean success, String mensaje, T data, LocalDateTime timestamp) {
        this.success = success;
        this.mensaje = mensaje;
        this.data = data;
        this.timestamp = timestamp;
    }

    public static <T> ApiResponse<T> exito(T data, String mensaje) {
        ApiResponse<T> r = new ApiResponse<>();
        r.success = true;
        r.mensaje = mensaje;
        r.data = data;
        r.timestamp = LocalDateTime.now();
        return r;
    }

    public static <T> ApiResponse<T> error(String mensaje) {
        ApiResponse<T> r = new ApiResponse<>();
        r.success = false;
        r.mensaje = mensaje;
        r.timestamp = LocalDateTime.now();
        return r;
    }

    public static <T> Builder<T> builder() { return new Builder<>(); }

    public static class Builder<T> {
        private Boolean success;
        private String mensaje;
        private T data;
        private LocalDateTime timestamp;

        public Builder<T> success(Boolean v)       { this.success = v; return this; }
        public Builder<T> mensaje(String v)        { this.mensaje = v; return this; }
        public Builder<T> data(T v)                { this.data = v; return this; }
        public Builder<T> timestamp(LocalDateTime v){ this.timestamp = v; return this; }

        public ApiResponse<T> build() {
            return new ApiResponse<>(success, mensaje, data, timestamp);
        }
    }

    public Boolean getSuccess()              { return success; }
    public void setSuccess(Boolean success)  { this.success = success; }
    public String getMensaje()               { return mensaje; }
    public void setMensaje(String mensaje)   { this.mensaje = mensaje; }
    public T getData()                       { return data; }
    public void setData(T data)              { this.data = data; }
    public LocalDateTime getTimestamp()      { return timestamp; }
    public void setTimestamp(LocalDateTime t){ this.timestamp = t; }
}
