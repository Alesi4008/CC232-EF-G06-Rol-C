# Protocolo experimental

## Ejecución reproducible (JDK 17, `-Xmx512m`)

```bash
bash test.sh
```

La campaña completa de AMQ y la corrida externa $128 \times 128$ se ejecutan en [CC232-EF-G06](https://github.com/crydafan/CC232-EF-G06):

```bash
bash benchmark.sh results/raw
bash run.sh \
  --exp0 data/external/exp0.ppm \
  --exp1 data/external/exp1.ppm \
  --exp2 data/external/exp2.ppm \
  --regions data/external/regions.csv \
  --out results/external
```

## Diseño

- Variantes AMQ sobre $Q(x, y)$: `ScanMinQuery` (escaneo directo) frente a `BlockMinIndex` con $B = \max(2, \lfloor \sqrt{\min(W, H)} \rfloor)$, incluyendo bloques parciales en bordes.
- Desempate determinista: menor $Q(x, y)$, luego menor $y$, luego menor $x$.
- Contadores en `OperationCounters`: `buildReads`, `queryQualityReads`, `queryBlockReads`, `comparisons` y `estimatedBytes`.
- Estructuras del rol: `QualityAgenda` (S07, min-heap por `(minimum, id)`), `RegionKeys` (S09, capacidad $2^d$ con `shouldGrow` y `growWindowIndex`), `QualityStats` (S10, mapa de bins, `HashKeySet` y `AvlKeySet`) y `FusionRun` (S13, publicación atómica `publishQuality`).

## Observaciones de los datos reales

- En $32 \times 32$ ($B = 5$), la grilla coincide con los bloques y `block` evita lecturas directas de píxeles ($0$ lecturas de $Q$, $49$ de bloque frente a $1024$ en `scan`).
- En $128 \times 128$ ($B = 11$), los bordes desalineados obligan a escanear intersecciones parciales, pero `block` baja las lecturas de $Q$ de $16384$ a $12028$ (más $36$ de bloque) usando $2304$ bytes de índice.
- En las 18 corridas deterministas de `results/raw/amq_benchmark.csv` ($3$ tamaños $\times$ $3$ regímenes $\times$ $2$ variantes) se verificó equivalencia exacta $(\text{minimum}, x, y)$ entre `scan` y `block`.
