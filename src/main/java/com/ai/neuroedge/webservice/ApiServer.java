package com.ai.neuroedge.webservice;

import static spark.Spark.*;
import com.google.gson.Gson;

/**
 * Servidor REST leve usando SparkJava.
 * Permite expor endpoints para estratégias, previsões e status.
 */
public class ApiServer {

    private static final Gson gson = new Gson();

    public static void start() {
        port(8080);
        System.out.println("🚀 NeuroEdge REST API iniciada em http://localhost:8080");

        get("/health", (req, res) -> gson.toJson(new ApiResponse("OK", "Servidor ativo")));
        get("/predict/:symbol", (req, res) -> ApiController.handlePrediction(req.params(":symbol")));
        get("/strategy/:name", (req, res) -> ApiController.handleStrategy(req.params(":name")));
        get("/report", (req, res) -> ApiController.handleReport());
    }

    public static void stopServer() {
        stop();
        System.out.println("🛑 Servidor encerrado.");
    }
}
