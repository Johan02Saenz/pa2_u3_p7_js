#Unidad 3

En la entidad padre no se debe programar ningun vinculo con en hijo ya que el padre puede existir sin el hijo. <br>
```java
    @OneToOne //anotacion de cardinalidad
    @JoinColumn(name="pasa_id_persona") // join con la debida columna
    private Persona persona; // atributo con el objeto 

```
