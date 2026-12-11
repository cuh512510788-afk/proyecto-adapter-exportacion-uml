package mx.com.cuh.adaptador.cliente;

import mx.com.cuh.adaptador.objetivo.ExportadorDiagrama;

/**
 * Cliente que utiliza unicamente la interfaz objetivo ExportadorDiagrama
 * y desconoce por completo la clase incompatible MotorGraficoLegado.
 */
public class ClienteDocumentacionArquitectura {
    private final ExportadorDiagrama exportador;

    public ClienteDocumentacionArquitectura(ExportadorDiagrama exportador) {
        this.exportador = exportador;
    }

    public void generarDiagrama(String tituloDiagrama, String contenidoXml) {
        System.out.println("[Cliente] Solicitando exportacion SVG -> titulo='" + tituloDiagrama + "'");
        String resultado = exportador.exportarSvg(tituloDiagrama, contenidoXml);
        System.out.println("  " + resultado);
        System.out.println();
    }
}
