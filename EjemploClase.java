import anotaciones.*;

@DocumentacionClase(
    nombre = "Usuario",
    autor = "Diego Gonzalez",
    descripcion = "Clase que representa un usuario del sistema",
    version = "1.0"
)
class Usuario {  
    
    @DocumentacionAtributo(descripcion = "ID único del usuario")
    private Long id;
    
    @DocumentacionAtributo(descripcion = "Nombre completo")
    private String nombre;
    
    @DocumentacionAtributo(descripcion = "Correo electrónico")
    private String email;
    
    public Usuario() {}
    
    public Usuario(Long id, String nombre, String email) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
    }
    
    @DocumentacionMetodo(descripcion = "Obtiene el ID del usuario")
    public Long getId() {
        return id;
    }
    
    @DocumentacionMetodo(descripcion = "Establece el ID del usuario")
    public void setId(Long id) {
        this.id = id;
    }
    
    @DocumentacionMetodo(descripcion = "Obtiene el nombre del usuario")
    public String getNombre() {
        return nombre;
    }
    
    @DocumentacionMetodo(descripcion = "Establece el nombre del usuario")
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    @DocumentacionMetodo(descripcion = "Obtiene el email del usuario")
    public String getEmail() {
        return email;
    }
    
    @DocumentacionMetodo(descripcion = "Establece el email del usuario")
    public void setEmail(String email) {
        this.email = email;
    }
    
    @Override
    @DocumentacionMetodo(descripcion = "Representación en texto del usuario")
    public String toString() {
        return "Usuario{id=" + id + ", nombre='" + nombre + "', email='" + email + "'}";
    }
}