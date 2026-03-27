import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Parameter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import anotaciones.DocumentacionAtributo;
import anotaciones.DocumentacionClase;
import anotaciones.DocumentacionMetodo;

public class DocumentacionProcessor {
    
    private Class<?> clase;
    private Map<String, Object> documentacion;
    
    public DocumentacionProcessor(Class<?> clase) {
        this.clase = clase;
        this.documentacion = new HashMap<>();
        procesarClase();
    }
    
    private void procesarClase() {
        Map<String, Object> infoClase = new HashMap<>();
        
        DocumentacionClase docClase = clase.getAnnotation(DocumentacionClase.class);
        
        if (docClase != null) {
            infoClase.put("nombre", docClase.nombre());
            infoClase.put("autor", docClase.autor());
            infoClase.put("descripcion", docClase.descripcion());
            infoClase.put("version", docClase.version());
        } else {
            infoClase.put("nombre", clase.getSimpleName());
            infoClase.put("autor", "No especificado");
            infoClase.put("descripcion", "Sin descripción");
            infoClase.put("version", "1.0");
        }
        
        // Verificar si es subclase
        if (clase.getSuperclass() != null && !clase.getSuperclass().equals(Object.class)) {
            infoClase.put("superClase", clase.getSuperclass().getSimpleName());
        } else {
            infoClase.put("superClase", null);
        }
        
        infoClase.put("modificadores", Modifier.toString(clase.getModifiers()));
        
        documentacion.put("clase", infoClase);
        
        procesarAtributos();
        procesarMetodos();
        procesarConstructores();
    }
    
    private void procesarAtributos() {
        List<Map<String, Object>> atributos = new ArrayList<>();
        Field[] fields = clase.getDeclaredFields();
        
        for (Field field : fields) {
            Map<String, Object> atributo = new HashMap<>();
            atributo.put("nombre", field.getName());
            atributo.put("tipo", field.getType().getSimpleName());
            atributo.put("modificadores", Modifier.toString(field.getModifiers()));
            
            DocumentacionAtributo docAtributo = field.getAnnotation(DocumentacionAtributo.class);
            atributo.put("descripcion", docAtributo != null ? docAtributo.descripcion() : "Sin descripción");
            
            atributos.add(atributo);
        }
        
        documentacion.put("atributos", atributos);
    }
    
    private void procesarMetodos() {
        List<Map<String, Object>> metodos = new ArrayList<>();
        Method[] methods = clase.getDeclaredMethods();
        
        for (Method method : methods) {
            Map<String, Object> metodo = new HashMap<>();
            metodo.put("nombre", method.getName());
            metodo.put("tipoRetorno", method.getReturnType().getSimpleName());
            metodo.put("modificadores", Modifier.toString(method.getModifiers()));
            
            // Parámetros
            Parameter[] params = method.getParameters();
            List<Map<String, String>> parametros = new ArrayList<>();
            for (Parameter param : params) {
                Map<String, String> parametro = new HashMap<>();
                parametro.put("nombre", param.getName());
                parametro.put("tipo", param.getType().getSimpleName());
                parametros.add(parametro);
            }
            metodo.put("parametros", parametros);
            
            // Detectar getters y setters
            metodo.put("esGetter", esGetter(method));
            metodo.put("esSetter", esSetter(method));
            
            if (esGetter(method)) {
                metodo.put("atributoAsociado", obtenerAtributoGetter(method));
            } else if (esSetter(method)) {
                metodo.put("atributoAsociado", obtenerAtributoSetter(method));
            }
            
            metodo.put("esSobreescrito", method.getDeclaringClass() != clase);
            
            DocumentacionMetodo docMetodo = method.getAnnotation(DocumentacionMetodo.class);
            if (docMetodo != null) {
                metodo.put("descripcion", docMetodo.descripcion());
                metodo.put("parametrosDoc", docMetodo.parametros());
                metodo.put("retornoDoc", docMetodo.retorno());
            } else {
                metodo.put("descripcion", "Sin descripción");
            }
            
            metodos.add(metodo);
        }
        
        documentacion.put("metodos", metodos);
    }
    
    private void procesarConstructores() {
        List<Map<String, Object>> constructores = new ArrayList<>();
        Constructor<?>[] constructors = clase.getDeclaredConstructors();
        
        for (Constructor<?> constructor : constructors) {
            Map<String, Object> constructorInfo = new HashMap<>();
            constructorInfo.put("nombre", clase.getSimpleName());
            constructorInfo.put("modificadores", Modifier.toString(constructor.getModifiers()));
            
            Parameter[] params = constructor.getParameters();
            List<Map<String, String>> parametros = new ArrayList<>();
            for (Parameter param : params) {
                Map<String, String> parametro = new HashMap<>();
                parametro.put("nombre", param.getName());
                parametro.put("tipo", param.getType().getSimpleName());
                parametros.add(parametro);
            }
            constructorInfo.put("parametros", parametros);
            
            constructores.add(constructorInfo);
        }
        
        documentacion.put("constructores", constructores);
    }
    
    private boolean esGetter(Method method) {
        String name = method.getName();
        return (name.startsWith("get") || name.startsWith("is")) 
                && method.getParameterCount() == 0 
                && !method.getReturnType().equals(void.class);
    }
    
    private boolean esSetter(Method method) {
        String name = method.getName();
        return name.startsWith("set") 
                && method.getParameterCount() == 1 
                && method.getReturnType().equals(void.class);
    }
    
    private String obtenerAtributoGetter(Method method) {
        String name = method.getName();
        if (name.startsWith("get")) {
            return Character.toLowerCase(name.charAt(3)) + name.substring(4);
        } else if (name.startsWith("is")) {
            return Character.toLowerCase(name.charAt(2)) + name.substring(3);
        }
        return null;
    }
    
    private String obtenerAtributoSetter(Method method) {
        String name = method.getName();
        if (name.startsWith("set")) {
            return Character.toLowerCase(name.charAt(3)) + name.substring(4);
        }
        return null;
    }
    
    public Map<String, Object> getDocumentacion() {
        return documentacion;
    }
}