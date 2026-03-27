import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class MarkdownGenerator {
    
    public static void generarDocumentacion(Map<String, Object> documentacion, String nombreArchivo) {
        StringBuilder md = new StringBuilder();
        
        Map<String, Object> clase = (Map<String, Object>) documentacion.get("clase");
        
        // Encabezado
        md.append("# Documentación: ").append(clase.get("nombre")).append("\n\n");
        
        // Información de la clase
        md.append("## Información de la Clase\n\n");
        md.append("| Propiedad | Valor |\n");
        md.append("|-----------|-------|\n");
        md.append("| **Nombre** | `").append(clase.get("nombre")).append("` |\n");
        md.append("| **Autor** | ").append(clase.get("autor")).append(" |\n");
        md.append("| **Versión** | ").append(clase.get("version")).append(" |\n");
        md.append("| **Modificadores** | `").append(clase.get("modificadores")).append("` |\n");
        
        if (clase.get("superClase") != null) {
            md.append("| **Extiende de** | `").append(clase.get("superClase")).append("` |\n");
        }
        
        md.append("\n**Descripción:** ").append(clase.get("descripcion")).append("\n\n");
        
        // Atributos
        md.append("---\n\n");
        md.append("## Atributos\n\n");
        
        List<Map<String, Object>> atributos = (List<Map<String, Object>>) documentacion.get("atributos");
        if (!atributos.isEmpty()) {
            md.append("| Nombre | Tipo | Modificadores | Descripción |\n");
            md.append("|--------|------|---------------|-------------|\n");
            
            for (Map<String, Object> attr : atributos) {
                md.append("| `").append(attr.get("nombre")).append("` | ");
                md.append("`").append(attr.get("tipo")).append("` | ");
                md.append("`").append(attr.get("modificadores")).append("` | ");
                md.append(attr.get("descripcion")).append(" |\n");
            }
        } else {
            md.append("*No hay atributos definidos*\n");
        }
        
        // Constructores
        md.append("\n---\n\n");
        md.append("## Constructores\n\n");
        
        List<Map<String, Object>> constructores = (List<Map<String, Object>>) documentacion.get("constructores");
        if (!constructores.isEmpty()) {
            for (Map<String, Object> cons : constructores) {
                md.append("### `").append(cons.get("nombre"));
                List<Map<String, String>> params = (List<Map<String, String>>) cons.get("parametros");
                md.append("(");
                for (int i = 0; i < params.size(); i++) {
                    if (i > 0) md.append(", ");
                    md.append(params.get(i).get("tipo")).append(" ").append(params.get(i).get("nombre"));
                }
                md.append(")`\n\n");
                md.append("**Modificadores:** `").append(cons.get("modificadores")).append("`\n\n");
            }
        } else {
            md.append("*No hay constructores definidos*\n");
        }
        
        // Métodos
        md.append("\n---\n\n");
        md.append("## Métodos\n\n");
        
        List<Map<String, Object>> metodos = (List<Map<String, Object>>) documentacion.get("metodos");
        if (!metodos.isEmpty()) {
            for (Map<String, Object> metodo : metodos) {
                md.append("### `").append(metodo.get("nombre"));
                List<Map<String, String>> params = (List<Map<String, String>>) metodo.get("parametros");
                md.append("(");
                for (int i = 0; i < params.size(); i++) {
                    if (i > 0) md.append(", ");
                    md.append(params.get(i).get("tipo")).append(" ").append(params.get(i).get("nombre"));
                }
                md.append(")`\n\n");
                
                md.append("**Retorno:** `").append(metodo.get("tipoRetorno")).append("`  \n");
                md.append("**Modificadores:** `").append(metodo.get("modificadores")).append("`  \n");
                md.append("**Descripción:** ").append(metodo.get("descripcion")).append("\n\n");
                
                // Etiquetas especiales
                List<String> tags = new ArrayList<>();
                if ((boolean) metodo.get("esGetter")) tags.add("🔍 Getter");
                if ((boolean) metodo.get("esSetter")) tags.add("✏️ Setter");
                if ((boolean) metodo.get("esSobreescrito")) tags.add("🔄 Sobreescrito");
                
                if (!tags.isEmpty()) {
                    md.append("**Etiquetas:** ");
                    for (String tag : tags) {
                        md.append("`").append(tag).append("` ");
                    }
                    md.append("\n\n");
                }
                
                if (metodo.get("atributoAsociado") != null) {
                    md.append("**Atributo asociado:** `").append(metodo.get("atributoAsociado")).append("`\n\n");
                }
                
                if (!params.isEmpty()) {
                    md.append("**Parámetros:**\n");
                    for (Map<String, String> param : params) {
                        md.append("- `").append(param.get("nombre")).append("`: ");
                        md.append(param.get("tipo")).append("\n");
                    }
                    md.append("\n");
                }
            }
        } else {
            md.append("*No hay métodos definidos*\n");
        }
        
        // Guardar archivo
        try (FileWriter writer = new FileWriter(nombreArchivo + ".md")) {
            writer.write(md.toString());
            System.out.println(" Documentación generada: " + nombreArchivo + ".md");
        } catch (IOException e) {
            System.err.println(" Error: " + e.getMessage());
        }
    }
}