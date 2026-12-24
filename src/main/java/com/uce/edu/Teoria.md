#Unidad 3

##Relacion 1:1 @OneToOne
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

##Relacion 1:N y N:1

La clase padre(la que tiene varios de un mismo tipo), se le agrega un argumento de tipo List

La clase Hija solo tiene un atributo de la clase padre 
<br>
1:N Cliente => Pedidos<br>
```java
    @OneToMany(mappedBy = "cliente")
    private List<Pedido> pedidos;

```
Argumentos :
- mappedBy -> atributo de relacion con la otra entidad
<br>
N:1 Pedidos => Cliente
<br>