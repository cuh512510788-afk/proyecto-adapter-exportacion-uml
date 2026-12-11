package mx.com.cuh.adaptador;

import mx.com.cuh.adaptador.adaptador.AdaptadorMotorGraficoSvg;
import mx.com.cuh.adaptador.cliente.ClienteDocumentacionArquitectura;
import mx.com.cuh.adaptador.objetivo.ExportadorDiagrama;
import mx.com.cuh.adaptador.proveedor.MotorGraficoLegado;

public class Main {
    public static void main(String[] args) {
        System.out.println("===================================================================");
        System.out.println("     DEMOSTRACION PATRON ADAPTER - EXPORTACION DE DIAGRAMAS SVG    ");
        System.out.println("===================================================================\n");

        MotorGraficoLegado motorExistente = new MotorGraficoLegado();
        ExportadorDiagrama adaptador = new AdaptadorMotorGraficoSvg(motorExistente, 1200, 800);
        ClienteDocumentacionArquitectura cliente = new ClienteDocumentacionArquitectura(adaptador);

        cliente.generarDiagrama(
            "Diagrama Clases Patron Adapter",
            "<svg><rect width='100' height='50'/></svg>"
        );

        cliente.generarDiagrama(
            "Diagrama Secuencia Flujo Agéntico",
            "<svg><line x1='10' y1='10' x2='120' y2='10'/></svg>"
        );
    }
}
