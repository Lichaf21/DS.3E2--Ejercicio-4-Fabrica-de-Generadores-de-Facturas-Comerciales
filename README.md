# DS.3E2--Ejercicio-4-Fabrica-de-Generadores-de-Facturas-Comerciales

Explicación y Razonamiento de la Solución

En este ejercicio se requiere emitir comprobantes de pago en distintos formatos (Factura PDF y Ticket de caja), aplicando reglas de formato y cálculo de impuestos para cada uno. Para evitar acoplar el sistema de ventas con los detalles de cada formato, utilicé el patrón Factory Method.

El razonamiento de la solución fue el siguiente:

* La interfaz (GeneradorComprobante): Define los métodos obligatorios para validar los montos y emitir el documento. Esto permite que el sistema maneje cualquier tipo de comprobante de forma unificada.
* Los productos concretos (GeneradorFacturaPDF y GeneradorTicket): Implementan la interfaz encapsulando la lógica de formato específica, la presentación de los impuestos y la validación de los datos monetarios.
* El Creador Abstracto (CreadorComprobante): Contiene el método abstracto crearGenerador y el método procesarEmision. Este último coordina la validación interna de los montos antes de llamar a la emisión del comprobante.
* Las factorías concretas (CreadorFacturaPDF y CreadorTicket): Sobrescriben el método de fábrica para instanciar el generador correspondiente a cada tipo de comprobante comercial.

De esta manera, el sistema base valida los importes y solicita la emisión sin preocuparse por la representación visual ni el formato de archivo final.


<img width="920" height="810" alt="image" src="https://github.com/user-attachments/assets/746022c3-d822-417a-bfec-2d293da08e24" />
