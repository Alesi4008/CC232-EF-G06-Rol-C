# Contribuciones

| Fecha | Tarea realizada | Archivos afectados | Prueba / Verificación | SHA (personal / integrado) |
| --- | --- | --- | --- | --- |
| 2026-12-03 | Inicialización del repositorio con plantilla base JDK 17 | `.gitignore`, `pom.xml`, `src/main/java/com/example/qualityqueries/Main.java` | `javac --release 17` | `894d640d457ce316d2d8f0f961b85f602c665f20` |
| 2026-12-03 | Definición de DTOs base `QualityMap`, `Region`, `QueryResult` y `OperationCounters` | `src/main/java/com/example/qualityqueries/model/*.java` | `javac --release 17` | `09060d5d7060351293775895036c0fc58a6d037c` |
| 2026-12-03 | Implementación de `QualityAgenda` con min-heap | `src/main/java/com/example/qualityqueries/QualityAgenda.java` | `javac --release 17` | `6eb70f5af8ae4c37ec44416b4cf6e8870180dffc` |
| 2026-12-04 | Tabla hash base `RegionKeys` con encadenamiento | `src/main/java/com/example/qualityqueries/RegionKeys.java` | `javac --release 17` | `776cdae0c7ab65b955f2e885d294e797948d6dc4` |
| 2026-12-04 | `shouldGrow` y `growWindowIndex` en `RegionKeys` | `src/main/java/com/example/qualityqueries/RegionKeys.java` | `javac --release 17` | `130fd25df1fbfaf7f874b0bcdd2bd2e4f9b3a926` |
| 2026-12-06 | Baseline `ScanMinQuery` con desempate y contadores | `src/main/java/com/example/qualityqueries/ScanMinQuery.java` | `javac --release 17` | `d7a28f3ffbfdf20625e6f1f901dcad40e308a1b4` |
| 2026-12-10 | Preprocesamiento por bloques en `BlockMinIndex` | `src/main/java/com/example/qualityqueries/BlockMinIndex.java` | `javac --release 17` | `53b5fe6024249dd65305eed2ec1be536fb5304ef` |
| 2026-12-10 | Consulta por bloques completos y bordes parciales | `src/main/java/com/example/qualityqueries/BlockMinIndex.java` | `javac --release 17` | `d1c3b82dcb49c9242ce77d2853f9d07b332d1506` |
| 2026-12-11 | Mapa encadenado de frecuencias en `QualityStats` | `src/main/java/com/example/qualityqueries/QualityStats.java` | `javac --release 17` | `f03045014aa827fb4d2f5072d0a350e03c3bc01e` |
| 2026-12-13 | Publicación atómica de resultados en `FusionRun` | `src/main/java/com/example/qualityqueries/FusionRun.java` | `javac --release 17` | `baadeeab9376cda483ec6d66edffd99d21b4dbf4` |
| 2026-12-13 | Conjuntos `HashKeySet` y `AvlKeySet` en `QualityStats` | `src/main/java/com/example/qualityqueries/QualityStats.java` | `javac --release 17` | `083eb12f061e38d6d7cf895df0b5104f4807eab1` |
| 2026-12-14 | Pruebas unitarias falsables y script `test.sh` | `src/test/java/com/example/qualityqueries/Tests.java`, `test.sh` | `bash test.sh` (`ROL_C_TESTS_OK`) | `1c27bc4c56d0bc707bbf67ef7395e2cb001d27b5` |
