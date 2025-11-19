# ███╗   ██╗███╗   ███╗███████╗███████╗███████╗ ██████╗ ██████╗ ███████╗
# ████╗  ██║████╗ ████║██╔════╝██╔════╝██╔════╝██╔═══██╗██╔══██╗██╔════╝
# ██╔██╗ ██║██╔████╔██║█████╗  ███████╗█████╗  ██║   ██║██████╔╝█████╗
# ██║╚██╗██║██║╚██╔╝██║██╔══╝  ╚════██║██╔══╝  ██║   ██║██╔══██╗██╔══╝
# ██║ ╚████║██║ ╚═╝ ██║███████╗███████║███████╗╚██████╔╝██║  ██║███████╗
# ╚═╝  ╚═══╝╚═╝     ╚═╝╚══════╝╚══════╝╚══════╝ ╚═════╝ ╚═╝  ╚═╝╚══════╝
#
# NeuroEdge — Real-time ML trading helper (Forex / Crypto)
#
# Descrição
# ---------
# NeuroEdge é um projeto Java que combina streaming de preços, indicadores técnicos,
# e modelos de Deep Learning (DL4J) para análise e execução de estratégias de trading.
#
# Principais componentes:
#  - Conectores de Exchange / Broker (ex.: BinanceConnector)
#  - Streaming WebSocket / REST API (ApiServer, WebSocketStreamer)
#  - Pipeline de treino (ModelTrainer, TrainingPipeline)
#  - Modelos base (LSTM, Attention LSTM, CNN+LSTM)
#  - Monitoramento e relatórios (TrainingMonitor, ReportGenerator)
#
# Requisitos
# ----------
# - Java 11 ou superior (recomendado 11)
# - Maven 3.6+
# - Internet para baixar dependências e acessar exchanges (p.ex. Binance REST)
# - GPUs são opcionais; a configuração atual é para CPU (nd4j-native-platform)
#
# Instalação e build
# ------------------
# 1. Clone o repositório / obtenha o código
#    $ git clone <repo>
#
# 2. Ajuste `config.properties` (ver seção abaixo)
#
# 3. Build com Maven:
#    $ mvn clean package
#
#    Observações:
#    - O projeto está configurado para gerar um JAR “fat” (ex.: maven-shade-plugin).
#    - Se houver erro de dependências DL4J, verifique as versões em `pom.xml`.
#
# Execução (modo desenvolvimento)
# ------------------------------
#  - Executar a classe principal que inicializa a API/servidor:
#    $ java -jar target/NeuroEdge-1.0-SNAPSHOT-shaded.jar
#
#  - Alternativamente, executar via IDE (IntelliJ/Eclipse): execute `com.ai.neuroedge.webservice.ApiServer`
#
# Configuração (config.properties)
# --------------------------------
# Arquivo: `config.properties`
#
# Exemplos de chaves:
#   api.server.port=8080
#   binance.api.key=YOUR_KEY
#   binance.secret.key=YOUR_SECRET
#   training.epochs=50
#   training.batchSize=64
#   data.file.path=./data/prices.csv
#
# API / Endpoints (básicos)
# -------------------------
# - GET  /health        -> retorna status do serviço
# - GET  /price?symbol=BTCUSDT -> retorna preço atual via conector (Binance)
# - POST /train         -> dispara pipeline de treino (usuário/admin)
# - GET  /models        -> lista modelos disponíveis
# - POST /order         -> envia ordem (simulada) via conector
#
# Exemplo curl:
#   $ curl "http://localhost:8080/price?symbol=BTCUSDT"
#
# Estrutura do projeto
# --------------------
# src/main/java/com/ai/neuroedge/
# ├─ webservice/        # API, Connectors, Server bootstrap
# ├─ data/              # DataLoader, DataStreamer, DataSplitter
# ├─ indicators/        # Indicadores técnicos (EMA, Bollinger, etc.)
# ├─ models/            # Implementações de modelos (LSTM, CNNLSTM, etc.)
# ├─ training/          # Pipelines de treino, Monitor, Trainer
# └─ reporting/         # Geração de relatórios e gráficos
#
# Boas práticas / Dicas
# ---------------------
# - Use Jackson para parsing JSON em produção (mais robusto que org.json).
# - Verifique shapes de entrada/saída para RNNs: [miniBatchSize, features, timeSeriesLength].
# - Para treinar e predição em RNNs, finalize com `RnnOutputLayer` (ou use ComputationGraph + LastTimeStepVertex).
# - Isolar connectors (BinanceConnector) e não expor chaves diretamente no repositório.
#
# Troubleshooting
# ---------------
# Erros comuns:
# - "package org.json does not exist" -> adicionar dependência `org.json:json` ou migrar para Jackson.
# - "Final layer is not an IOutputLayer" -> trocar LastTimeStep por RnnOutputLayer ou converter para ComputationGraph.
# - "Nenhum atributo de manifesto principal" -> configurar plugin de shade/jar com Main-Class.
#
# Contribuição
# ------------
# 1. Fork do repositório
# 2. Criar branch feature/x
# 3. Testar localmente e submeter PR
#
# Licença
# -------
# (Especifique aqui a licença do projeto — p.ex. MIT)
#
# Contato
# -------
# desenvolvedor: rafael vianna
#
