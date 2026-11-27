package Controlador;

import Modelo.CuerpoDeAgua;
import java.util.ArrayList;

public class AnalizadorDeAgua {

    private ArrayList<CuerpoDeAgua> lista;

    public AnalizadorDeAgua(ArrayList<CuerpoDeAgua> lista) {
        this.lista = lista;
    }

    public String reporteNiveles() {
        StringBuilder sb = new StringBuilder("=== NIVEL DE RIESGO ===\n");
        for (CuerpoDeAgua c : lista) {
            sb.append("ID: ").append(c.getId())
              .append(" | ").append(c.getNombre())
              .append(" | IRCA: ").append(c.getIrca())
              .append(" | Nivel: ").append(c.nivel())
              .append("\n");
        }
        return sb.toString();
    }

    public int contarMedioOInferior() {
        int contador = 0;
        for (CuerpoDeAgua c : lista) {
            String nivel = c.nivel();
            if (nivel.equals("MEDIO") || nivel.equals("BAJO") || nivel.equals("SIN RIESGO")) {
                contador++;
            }
        }
        return contador;
    }

    public String nombresRiesgoMedio() {
        StringBuilder sb = new StringBuilder();
        boolean encontro = false;
        for (CuerpoDeAgua c : lista) {
            if (c.nivel().equals("MEDIO")) {
                sb.append(c.getNombre()).append("\n");
                encontro = true;
            }
        }
        return encontro ? sb.toString() : "NA";
    }

    public String ircaMasBaja() {
        if (lista.isEmpty()) return "No hay registros";
        
        CuerpoDeAgua menor = lista.get(0);
        for (CuerpoDeAgua c : lista) {
            if (c.getIrca() < menor.getIrca()) {
                menor = c;
            }
        }
        return "Nombre: " + menor.getNombre() + " | ID: " + menor.getId() 
             + " | IRCA: " + menor.getIrca();
    }

    public String procesarTodo(ArrayList<CuerpoDeAgua> lista1) {
        StringBuilder sb = new StringBuilder();
        sb.append(reporteNiveles()).append("\n");
        sb.append("=== CUERPOS CON RIESGO MEDIO O INFERIOR ===\n");
        sb.append("Cantidad: ").append(contarMedioOInferior()).append("\n\n");
        sb.append("=== NOMBRES CON RIESGO MEDIO ===\n");
        sb.append(nombresRiesgoMedio()).append("\n\n");
        sb.append("=== IRCA MÁS BAJA ===\n");
        sb.append(ircaMasBaja()).append("\n");
        return sb.toString();
    }
}