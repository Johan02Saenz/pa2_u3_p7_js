#Unidad 3

En la entidad padre no se debe programar ningun vinculo con en hijo ya que el padre puede existir sin el hijo. <br>
```java
    @OneToOne //anotacion de cardinalidad
    @JoinColumn(name="pasa_id_persona") // join con la debida columna
    private Persona persona; // atributo con el objeto 

```

Cada que se consulta se trae a la persona tambien (configuracion implicita)
Fecth -> que es lo que trae
    - EAGER: Configuracion predeterminada, trae el objeto de la relacion
    - LAZY: No trae el objeto de la relacion
