# Documentación del Flujo Agéntico de Desarrollo

## 1. Objetivo
Diseñar, implementar, modelar y documentar en Java un caso de uso con el patrón estructural **Adapter** para integrar `MotorGraficoLegado` con `ClienteDocumentacionArquitectura` mediante `ExportadorDiagrama`, cumpliendo con los criterios de aceptación y entregables en español.

## 2. Entradas
* Caso de uso: exportación de diagramas UML en SVG adaptando un motor gráfico legado con firma incompatible.
* Criterios de aceptación: cliente acoplado solo a la interfaz objetivo, adaptador que implementa la interfaz objetivo y traduce parámetros hacia el componente existente sin modificarlo, demostración de invocación y traducción en ejecución, y explicación en `README.md` de la incompatibilidad, responsabilidades de cada rol y limitación principal.
* Restricciones de formato: código Java en español, diagramas UML exclusivamente en `.svg` dentro de `docs/uml/`, infografía en `.pdf` y documentación del flujo agéntico.

## 3. Pasos del Flujo de Trabajo
1. **Identificación de incompatibilidad:** Definición de `ExportadorDiagrama` y `MotorGraficoLegado`.
2. **Implementación de adaptador y cliente:** Creación de `AdaptadorMotorGraficoSvg`, `ClienteDocumentacionArquitectura` y `Main`.
3. **Diagramación UML en SVG:** Generación de `docs/uml/diagrama_clases.svg` y `docs/uml/diagrama_secuencia.svg`.
4. **Documentación e infografía:** Redacción de `README.md`, `docs/flujo_agentico.md` y creación de `docs/infografia_patron.pdf`.
5. **Verificación:** Comprobación de compilación, traducción de parámetros en consola y cumplimiento de entregables.

## 4. Agentes y Herramientas Utilizadas
* **Asistente de IA (Gemini):** Diseño de arquitectura Adapter, redacción de código Java y documentación técnica, y generación de diagramas SVG.
* **Entorno Python (`reportlab` / `zipfile`):** Generación de `docs/infografia_patron.pdf` y empaquetado del proyecto en `.zip`.
* **JDK (`javac` / `java`):** Compilación y verificación de ejecución local.

## 5. Archivos Generados
* `src/mx/com/cuh/adaptador/Main.java`
* `src/mx/com/cuh/adaptador/objetivo/ExportadorDiagrama.java`
* `src/mx/com/cuh/adaptador/proveedor/MotorGraficoLegado.java`
* `src/mx/com/cuh/adaptador/adaptador/AdaptadorMotorGraficoSvg.java`
* `src/mx/com/cuh/adaptador/cliente/ClienteDocumentacionArquitectura.java`
* `README.md`
* `docs/flujo_agentico.md`
* `docs/uml/diagrama_clases.svg`
* `docs/uml/diagrama_secuencia.svg`
* `docs/infografia_patron.pdf`

## 6. Validación Humana
* **Verificación de desacoplamiento:** Se comprobó que `ClienteDocumentacionArquitectura` solo importa y usa `ExportadorDiagrama`.
* **Comprobación de traducción:** Se verificó en la salida de `Main` que el título se normaliza a `claveLienzo` y que se pasan `anchoPx`, `altoPx` y `cargaGrafica` a `MotorGraficoLegado` sin alterarlo.
* **Revisión de entregables:** Se confirmó que los diagramas UML estén en `.svg`, la infografía en `.pdf` y los nombres/mensajes en español.
