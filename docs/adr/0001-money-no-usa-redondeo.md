# ADR 0001: Money no redondea implícitamente

- Estado: Aceptado
- Fecha: 2026-12-15

## Contexto
`Money` representa montos monetarios con `BigDecimal` y normaliza la escala según
`Currency.getDefaultFractionDigits()`. Hay que decidir qué hacer cuando un monto trae
más decimales que los que admite la moneda (por ejemplo, `10.555` ARS).

## Decisión
El compact constructor usa `RoundingMode.UNNECESSARY`: un monto con más decimales de los
permitidos lanza `ArithmeticException`.
Los cálculos que generan decimales extra (intereses, prorrateos, comisiones) redondean
de forma explícita con `RoundingMode.HALF_EVEN` (redondeo bancario) antes de construir el `Money`.

## Consecuencias
- No se pierden ni se inventan centavos sin que quede visible en el código.
- Los montos inválidos que llegan por la API se rechazan (en la semana 2, se mapean a un 400 o 422).
- Cada cálculo tiene que decidir y documentar su redondeo; no hay un default "mágico".