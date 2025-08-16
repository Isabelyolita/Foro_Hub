package hub.foro.api.topico;


import jakarta.persistence.*;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;


@Table(name = "topicos")
@Entity(name = "Topico")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Topico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Boolean activo;
    private String titulo;
    private String mensaje;
    private String fechaCreacion;
    private String estado;
    private String autor;
    private String nombreCurso;

    public Topico(DatosRegistroTopico datos) {
        this.id = null;
        this.activo = true;
        this.titulo = datos.titulo();
        this.mensaje = datos.mensaje();
        this.fechaCreacion = datos.fechaCreacion();
        this.estado = datos.estado();
        this.autor = datos.autor();
        this.nombreCurso = datos.nombreCurso();

    }
    public void actualizarInformaciones(@Valid DatosActualizacionTopico datos) {
        if(datos.titulo()!= null){
            this.titulo = datos.titulo();
        }
        if(datos.autor()!= null){
            this.autor = datos.autor();
        }
        if(datos.estado()!= null){
            this.estado = datos.estado();
        }
    }

    public void eliminar() {
        this.activo =false;
    }
}