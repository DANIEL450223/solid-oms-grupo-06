
# Order Management System – Aplicación de SOLID

## 1. Información del equipo

- Grupo:06
- Integrantes:
  - Daniel Encalada
  - Jorge Ramos
  - Mayra Vargas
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
| ISP | NotificationService obligaba a las implementaciones a declarar métodos que no utilizaban (como envío por SMS o push), arrojando excepciones no soportadas. | Se segregó la interfaz específica EmailNotificationService y EmailNotification implementó únicamente el envío por correo, conectada desde OrderNotifier. | Evita dependencias de métodos innecesarios y mantiene implementaciones limpias y coherentes con su canal real. |
| DIP | OrderService dependía directamente de la implementación concreta MemoryOrderRepository instanciada en su interior, dificultando sustituir el almacenamiento. | Se introdujo la interfaz OrderRepository, se inyectó por constructor en OrderService (manteniendo el constructor por defecto) y se creó AlternativeOrderRepository. | Desacopla la lógica de negocio del almacenamiento concreto y permite intercambiar repositorios sin alterar OrderService. |

## 4. Verificación funcional

| Comprobación | Resultado (PASS / FAIL) |
|--------------|-------------------------|
| Compilación y ejecución | PASS |
| Ocho pruebas de regresión originales | PASS |
| Descuento VIP del 20 % | PASS |
| Pago inmediato y diferido | PASS |
| Generación de facturas y notificaciones | PASS |
| Funcionamiento con un repositorio alternativo | PASS |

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

La mejora de diseño más significativa fue desacoplar las dependencias concretas y separar responsabilidades mediante abstracciones como OrderRepository y EmailNotificationService, junto con la inyección por constructor y las políticas de descuento extensibles. Esto permitió añadir el descuento VIP del 20 % y sustituir el repositorio por AlternativeOrderRepository sin modificar la lógica central de OrderService ni romper las pruebas existentes. Al aislar cada componente en su propia responsabilidad o contrato, el sistema resulta más sencillo de probar, ampliar y mantener sin introducir regresiones en el flujo de procesamiento de pedidos.

## 6. Instrucciones de ejecución

Consultar el archivo GUIA_EJECUCION.md.

Si la refactorización requiere cambios en los comandos de
compilación o ejecución, actualizar dicho archivo.