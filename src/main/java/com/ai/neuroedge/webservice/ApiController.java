package com.ai.neuroedge.webservice;

import com.ai.neuroedge.models.*;
import com.ai.neuroedge.strategies.*;
import com.ai.neuroedge.reporting.*;
import java.util.*;

/**
 * Controlador dos endpoints. Liga os serviços do sistema com as requisições REST.
 */
public class ApiController {

    public static String handlePrediction(String symbol) {
        XGBoostModel model = new XGBoostModel();
        double prediction = model.predict(symbol);
        return new ApiResponse("OK", "Previsão gerada", Map.of("symbol", symbol, "prediction", prediction)).toJson();
    }

    public static String handleStrategy(String strategyName) {
        StrategyManager manager = new StrategyManager();
        String result = manager.runStrategy(strategyName);
        return new ApiResponse("OK", "Execução da estratégia " + strategyName, Map.of("result", result)).toJson();
    }

    public static String handleReport() {
        ReportGenerator generator = new ReportGenerator();
        String path = generator.generateSummaryReport();
        return new ApiResponse("OK", "Relatório gerado", Map.of("path", path)).toJson();
    }
}
