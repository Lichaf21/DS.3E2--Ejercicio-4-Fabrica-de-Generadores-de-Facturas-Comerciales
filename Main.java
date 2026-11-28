// 1. Interfaz del Producto
interface GeneradorComprobante {
    boolean validarDatos(double subtotal);
    void emitir(double subtotal, double porcentajeImpuesto);
}

// 2. Productos Concretos
class GeneradorFacturaPDF implements GeneradorComprobante {
    @Override
    public boolean validarDatos(double subtotal) {
        return subtotal > 0;
    }

    @Override
    public void emitir(double subtotal, double porcentajeImpuesto) {
        double impuesto = subtotal * (porcentajeImpuesto / 100);
        double total = subtotal + impuesto;
        System.out.println("[FACTURA PDF]");
        System.out.println("Formato: Documento PDF Estándar Comercial");
        System.out.println("Subtotal: $" + subtotal);
        System.out.println("Impuesto (" + porcentajeImpuesto + "%): $" + impuesto);
        System.out.println("Total Final: $" + total);
    }
}

class GeneradorTicket implements GeneradorComprobante {
    @Override
    public boolean validarDatos(double subtotal) {
        return subtotal > 0;
    }

    @Override
    public void emitir(double subtotal, double porcentajeImpuesto) {
        double impuesto = subtotal * (porcentajeImpuesto / 100);
        double total = subtotal + impuesto;
        System.out.println("[TICKET CAJA]");
        System.out.println("Formato: Ticket Simplificado Impreso");
        System.out.println("Subtotal: $" + subtotal);
        System.out.println("IVA incluido: $" + impuesto);
        System.out.println("TOTAL IMPORTE: $" + total);
    }
}

// 3. Creador Abstracto (Factory Method)
abstract class CreadorComprobante {
    // Método Fábrica Abstracto
    public abstract GeneradorComprobante crearGenerador();

    // Lógica de negocio principal que combina validación y emisión
    public void procesarEmision(double subtotal, double porcentajeImpuesto) {
        System.out.println("[SISTEMA DE VENTAS] Solicitando emisión de comprobante...");
        GeneradorComprobante generador = crearGenerador();
        if (!generador.validarDatos(subtotal)) {
            System.out.println("[ERROR] Los datos monetarios son inválidos. El subtotal debe ser mayor a cero.\n");
            return;
        }
        System.out.println("[SISTEMA DE VENTAS] Datos monetarios validados correctamente.");
        generador.emitir(subtotal, porcentajeImpuesto);
        System.out.println("[SISTEMA DE VENTAS] Comprobante emitido con éxito.\n");
    }
}

// 4. Creadores Concretos
class CreadorFacturaPDF extends CreadorComprobante {
    @Override
    public GeneradorComprobante crearGenerador() {
        return new GeneradorFacturaPDF();
    }
}

class CreadorTicket extends CreadorComprobante {
    @Override
    public GeneradorComprobante crearGenerador() {
        return new GeneradorTicket();
    }
}

// 5. Clase Principal Ejecutable
public class Main {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println(" FÁBRICA DE GENERADORES DE FACTURAS COMERCIALES ");
        System.out.println("==================================================\n");

        CreadorComprobante creadorFactura = new CreadorFacturaPDF();
        CreadorComprobante creadorTicket = new CreadorTicket();

        System.out.println("--- Caso 1: Emisión de Factura Estándar PDF ---");
        creadorFactura.procesarEmision(15000.0, 21.0);

        System.out.println("--- Caso 2: Emisión de Ticket Simplificado de Caja ---");
        creadorTicket.procesarEmision(3500.0, 21.0);

        System.out.println("--- Caso 3: Intento de emisión con datos inválidos ---");
        creadorFactura.procesarEmision(-500.0, 21.0);
    }
}

