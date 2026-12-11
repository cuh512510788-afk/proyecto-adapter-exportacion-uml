package mx.com.cuh.adaptador.adaptador;

import mx.com.cuh.adaptador.objetivo.ExportadorDiagrama;
import mx.com.cuh.adaptador.proveedor.MotorGraficoLegado;

/**
 * Adaptador (Adapter) que implementa ExportadorDiagrama, recibe MotorGraficoLegado
 * sin modificarlo y traduce los parametros de negocio al contrato del motor legado.
 */
public class AdaptadorMotorGraficoSvg implements ExportadorDiagrama {
    private final MotorGraficoLegado motorLegado;
    private final int anchoPorDefecto;
    private final int altoPorDefecto;

    public AdaptadorMotorGraficoSvg(MotorGraficoLegado motorLegado, int anchoPorDefecto, int altoPorDefecto) {
        this.motorLegado = motorLegado;
        this.anchoPorDefecto = anchoPorDefecto;
        this.altoPorDefecto = altoPorDefecto;
    }

    @Override
    public String exportarSvg(String tituloDiagrama, String contenidoXml) {
        String claveLienzoTraducida = normalizarClaveLienzo(tituloDiagrama);
        String contenidoNormalizado = contenidoXml == null ? "<svg/>" : contenidoXml.trim();
        String cargaTraducida = "formato=SVG|titulo=" + tituloDiagrama + "|xml=" + contenidoNormalizado;

        String salidaMotor = motorLegado.renderizarLienzoVectorial(
            claveLienzoTraducida,
            anchoPorDefecto,
            altoPorDefecto,
            cargaTraducida
        );
        return "[AdaptadorMotorGraficoSvg] Exportacion completada -> " + salidaMotor;
    }

    private String normalizarClaveLienzo(String tituloDiagrama) {
        if (tituloDiagrama == null || tituloDiagrama.isBlank()) {
            return "LIENZO-SIN-TITULO";
        }
        return tituloDiagrama.trim().toUpperCase().replaceAll("[^A-Z0-9]+", "-");
    }
}
