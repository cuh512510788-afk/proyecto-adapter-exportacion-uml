package mx.com.cuh.adaptador.proveedor;

/**
 * Componente existente (Adaptee) con interfaz incompatible: trabaja con
 * identificadores de lienzo, ancho/alto en pixeles y cadenas separadas por '|'.
 */
public class MotorGraficoLegado {

    public String renderizarLienzoVectorial(String claveLienzo, int anchoPx, int altoPx, String cargaGrafica) {
        return "MotorGraficoLegado[lienzo=" + claveLienzo
                + ", dimensiones=" + anchoPx + "x" + altoPx + "px"
                + ", datos=" + cargaGrafica + "]";
    }
}
