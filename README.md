# Consultas por regiones y publicación

Este es el repositorio personal de Yaimar Alexis Cabello Quevedo (rol C) para el tema asignado al grupo 6: Exposure Fusion and Regional Queries.

El repositorio integrador del equipo con los estándares, datos y resultados completos se encuentra en [CC232-EF-G06](https://github.com/crydafan/CC232-EF-G06).

## Alcance

Este módulo cubre la priorización de regiones débiles, el índice de consultas de mínimo por área y la publicación atómica de resultados sobre el mapa de calidad $Q(x, y)$:

- `QualityAgenda`: min-heap propio ordenado por $(\text{minimum}, \text{id})$ con desempate lexicográfico y `heapify`.
- `RegionKeys`: tabla hash encadenada con capacidad $2^d$, factor de carga $\alpha = n/m$, `shouldGrow` y `growWindowIndex` (rehash por reinserción).
- `QualityStats`: mapa encadenado de frecuencias por bin, conjunto hash (`HashKeySet`) y conjunto AVL (`AvlKeySet`).
- `ScanMinQuery` y `BlockMinIndex`: baseline de escaneo directo frente al índice por bloques con $B = \max(2, \lfloor \sqrt{\min(W, H)} \rfloor)$, bloques parciales en bordes y contadores instrumentados.
- `FusionRun`: fuente de verdad y publicación atómica (`publishQuality`) que evita corromper el estado ante filas inválidas.

## Estructura del repositorio

- `src/main/java/`: código fuente del módulo (`com.example.qualityqueries`)
- `src/test/java/`: pruebas unitarias y de verificación propias
- `CONTRIBUTIONS.md`: registro de tareas, archivos, pruebas y SHA
- `DECLARACIONES.md`: declaración de originalidad, fuentes y uso de IA

## Compilación y ejecución

```bash
bash run.sh
bash test.sh
```
