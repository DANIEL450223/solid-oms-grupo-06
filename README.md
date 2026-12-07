
# Order Management System – Aplicación de SOLID

## 1. Información del equipo

- Grupo:
- Integrantes:
  - 
  - 
  - 
  - 

## 2. Objetivo

Mejorar el diseño del proyecto Order Management System mediante
la aplicación de los cinco principios SOLID, conservando su
comportamiento funcional.

## 3. Aplicación de los principios SOLID

| Principio | Violación identificada | Solución implementada | Beneficio obtenido |
|-----------|------------------------|-----------------------|--------------------|
| SRP | OrderService manejaba el procesamiento de pedidos, la generación de facturas y las notificaciones. | Se separaron las responsabilidades de facturación y notificación en las clases InvoiceGenerator y OrderNotifier. | Facilita el mantenimiento y permite modificar las facturas y notificaciones sin afectar el procesamiento de pedidos. |
| OCP | DiscountCalculator utilizaba condicionales para determinar el descuento según el tipo de cliente. Cada nuevo descuento requería modificar la clase. | Se creó la interfaz DiscountPolicy, políticas independientes de descuento y un registro mediante Map. Se incorporó VIP con un descuento del 20 % sin modificar DiscountCalculator. | Facilita la incorporación de nuevas políticas, reduce el riesgo de regresiones y mantiene estable la lógica de cálculo. |
| LSP | DeferredPayment incumplía el contrato de Payment, que garantizaba el cobro completo inmediato. OrderService utilizaba instanceof para tratar el pago diferido de forma especial. | Se definió un contrato común que devuelve el importe cobrado inmediatamente, permitiendo el cobro total o diferido. Se eliminó instanceof y se incorporaron pruebas de sustitución. | Permite utilizar ambas modalidades mediante la misma abstracción, evita tratamientos especiales y conserva las reglas de negocio. |
| ISP       |                        |                       |                    |
| DIP       |                        |                       |                    |

## 4. Verificación funcional

| Comprobación | Resultado (PASS / FAIL) |
|--------------|-------------------------|
| Compilación y ejecución | |
| Ocho pruebas de regresión originales | |
| Descuento VIP del 20 % | |
| Pago inmediato y diferido | |
| Generación de facturas y notificaciones | |
| Funcionamiento con un repositorio alternativo | |

### 4.1. Pruebas adicionales de OCP

Para verificar las políticas de descuento, se incorporó la clase `DiscountPolicyTest`, que comprueba los tipos de clientes REGULAR, PREMIUM, OTHER y VIP.

Compilación:

```
javac -cp out -d out -sourcepath src test/DiscountPolicyTest.java
```

Ejecución:

```
java -cp out DiscountPolicyTest
```

Resultados esperados:

```
PASS: REGULAR = 9500 cents
PASS: PREMIUM = 9000 cents
PASS: OTHER = 10000 cents
PASS: VIP = 8000 cents
```

Las ocho pruebas originales se mantienen sin modificaciones. Las comprobaciones adicionales permiten verificar la incorporación de la política VIP y la conservación del comportamiento de las políticas existentes.

## 5. Conclusión grupal

Explica brevemente cuál fue la mejora de diseño más significativa
del proyecto y por qué.

Máximo 100 palabras.

## 6. Instrucciones de ejecución

Consultar el archivo GUIA_EJECUCION.md.

Si la refactorización requiere cambios en los comandos de
compilación o ejecución, actualizar dicho archivo.
