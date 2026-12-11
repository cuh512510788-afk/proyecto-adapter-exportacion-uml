package mx.com.cuh.adaptador.objetivo;

/**
 * Interfaz objetivo (Target) que necesita el cliente para exportar diagramas
 * de arquitectura y diseno sin depender de herramientas externas concretas.
 */
public interface ExportadorDiagrama {
    String exportarSvg(String tituloDiagrama, String contenidoXml);
}
