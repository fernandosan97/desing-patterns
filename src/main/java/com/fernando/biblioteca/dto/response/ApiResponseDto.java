package com.fernando.biblioteca.dto.response;

/**
 * DTO genérico para respuestas de la API
 */
public class ApiResponseDto<T> {

    private boolean success;
    private String message;
    private T data;
    private String error;

    // Constructores
    public ApiResponseDto() {}

    private ApiResponseDto(boolean success, String message, T data, String error) {
        this.success = success;
        this.message = message;
        this.data = data;
        this.error = error;
    }

    /**
     * Crear respuesta exitosa con datos
     */
    public static <T> ApiResponseDto<T> success(T data) {
        return new ApiResponseDto<>(true, "Operación exitosa", data, null);
    }

    /**
     * Crear respuesta exitosa con mensaje personalizado
     */
    public static <T> ApiResponseDto<T> success(String message, T data) {
        return new ApiResponseDto<>(true, message, data, null);
    }

    /**
     * Crear respuesta exitosa solo con mensaje
     */
    public static <T> ApiResponseDto<T> success(String message) {
        return new ApiResponseDto<>(true, message, null, null);
    }

    /**
     * Crear respuesta de error
     */
    public static <T> ApiResponseDto<T> error(String error) {
        return new ApiResponseDto<>(false, null, null, error);
    }

    /**
     * Crear respuesta de error con mensaje
     */
    public static <T> ApiResponseDto<T> error(String message, String error) {
        return new ApiResponseDto<>(false, message, null, error);
    }

    // Getters y Setters
    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }
}
