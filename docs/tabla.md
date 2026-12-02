# Tabla de relaciones

A continuación se presenta la recopilación de las relaciones identificadas en el diseño del proyecto.

| Componentes involucrados | Tipo de relación | Justificación |
|---|---|---|
| Kart y KartInfantil | Herencia | El kart infantil es un tipo de kart y reutiliza su número, tipo y estado |
| Kart y KartAdulto | Herencia | El kart adulto es un tipo de kart y solo define su propio precio |
| Kart y KartDoble | Herencia | El kart doble es un tipo de kart y solo define su propio precio |
| Cliente y Visitante | Interfaz | Visitante cumple el contrato de Cliente con su descuento y horas máximas |
| Cliente y Socio | Interfaz | Socio cumple el contrato de Cliente con su descuento y horas máximas |
| Renta y DetalleRenta (1 a 1..3) | Composición | Los detalles solo existen dentro de su renta y mueren con ella |
| DetalleRenta y Kart (0..* a 1) | Asociación | Cada detalle apunta a un kart que existe por su cuenta en el sistema |
| Renta y Cliente (0..* a 1) | Asociación | La renta guarda al cliente que la hizo, pero el cliente existe sin ella |
| Recibo y Renta | Dependencia | Recibo solo usa la renta como parámetro para armar el texto |
| Kart y Tipo | Dependencia | Kart usa el tipo para identificar a qué categoría pertenece |
| Kart y Estado | Dependencia | Kart usa el estado para saber si está libre o en uso |
