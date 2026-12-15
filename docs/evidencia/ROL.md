# Ficha de Evidencia

**Integrante:** Yaimar Alexis Cabello Quevedo  
**Repositorio:** `CC232-EF-G06-Rol-C`  
**Semanas coordinadas:** S07, S09, S10, S13

## Resumen de módulos y verificación

| Semana | Estructura / Operación | Archivo | Prueba en `src/test/java/com/example/qualityqueries/Tests.java` | SHA |
| --- | --- | --- | --- | --- |
| S07 | `QualityAgenda.nextTile` (min-heap propio, desempate $(\text{minimum}, \text{id})$ y `heapify`) | `src/main/java/com/example/qualityqueries/QualityAgenda.java` | `testQualityAgenda` | `6eb70f5af8ae4c37ec44416b4cf6e8870180dffc` |
| S09 | `RegionKeys.growWindowIndex` (capacidad $2^d$, factor de carga $\alpha = n/m$, `shouldGrow` y rehash) | `src/main/java/com/example/qualityqueries/RegionKeys.java` | `testRegionKeysGrow` | `130fd25df1fbfaf7f874b0bcdd2bd2e4f9b3a926` |
| S10 | `QualityStats.updateBins` (mapa encadenado de frecuencias, `HashKeySet` y `AvlKeySet`) | `src/main/java/com/example/qualityqueries/QualityStats.java` | `testQualityStats` | `083eb12f061e38d6d7cf895df0b5104f4807eab1` |
| S13 | `FusionRun.publishQuality` (fuente de verdad y publicación atómica ante lotes inválidos) | `src/main/java/com/example/qualityqueries/FusionRun.java` | `testFusionRunAtomic` | `baadeeab9376cda483ec6d66edffd99d21b4dbf4` |

## Consultas de mínimo por área

- Baseline `ScanMinQuery` con contadores instrumentados (`d7a28f3ffbfdf20625e6f1f901dcad40e308a1b4`).
- `BlockMinIndex` con tamaño de bloque $B = \max(2, \lfloor \sqrt{\min(W, H)} \rfloor)$, bloques parciales en bordes y equivalencia exacta frente a `ScanMinQuery` (`d1c3b82dcb49c9242ce77d2853f9d07b332d1506`).

## Ejecución

```bash
bash test.sh
# Salida esperada: ROL_C_TESTS_OK
```
