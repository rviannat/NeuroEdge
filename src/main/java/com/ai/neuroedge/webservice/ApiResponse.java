package com.ai.neuroedge.webservice;

import com.google.gson.Gson;
import java.util.Map;

/**
 * Modelo padrão de resposta JSON para todas as rotas.
 */
public class ApiResponse {
    private String status;
    private String message;
    private Map<String, Object> data;

    public ApiResponse(String status, String message) {
        this.status = status;
        this.message = message;
    }

    public ApiResponse(String status, String message, Map<String, Object> data) {
        this.status = status;
        this.message = message;
        this.data = data;
    }

    public String toJson() {
        return new Gson().toJson(this);
    }
}
