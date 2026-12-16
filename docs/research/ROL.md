# Ficha de Investigación CS166

## Tema seleccionado

Area Minimum Queries (AMQ) comparación entre escaneo directo (`ScanMinQuery`) y resumen por bloques (`BlockMinIndex`) con $B = \max(2, \lfloor \sqrt{\min(W, H)} \rfloor)$.

## Contrato, invariantes y complejidad

- Precondición: mapa $Q$ de dimensiones $W \times H$ y rectángulo válido $[x_0, x_1) \times [y_0, y_1)$.
- Desempate determinista: menor $Q(x, y)$; ante empate, menor $y$; luego menor $x$.
- Invariante de `BlockMinIndex`: cada bloque $(bx, by)$ almacena el mínimo exacto y su coordenada dentro de la intersección del bloque con $[0, W) \times [0, H)$ (incluidos bloques parciales en bordes).
- Preprocesamiento: $O(WH)$ lecturas de $Q$ y $16 \cdot \lceil W/B \rceil \cdot \lceil H/B \rceil$ bytes estimados.
- Consulta: $O(1)$ por bloque totalmente contenido y escaneo únicamente sobre la intersección en bloques parciales.

## Resultados observados (integrado)

- En $32 \times 32$ ($B = 5$, grilla alineada): `block` realiza $0$ lecturas directas de $Q$ y $49$ lecturas de bloque frente a $1024$ en `scan`.
- En $128 \times 128$ ($B = 11$, bordes parciales): `block` reduce las lecturas de $Q$ de $16384$ a $12028$ (más $36$ lecturas de bloque) usando $2304$ bytes.

## Referencias

- Brodal, Davoodi, Lewenstein, Raman y Satti (2012), *Two Dimensional Range Minimum Queries and Fibonacci Lattices*
- Mertens, Kautz y Van Reeth (2007), *Exposure Fusion*
- Pat Morin (2013), *Open Data Structures*
