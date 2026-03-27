package anotaciones;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface DocumentacionMetodo {
    String descripcion();
    String[] parametros() default {};
    String[] tiposParametros() default {};
    String retorno() default "void";
}