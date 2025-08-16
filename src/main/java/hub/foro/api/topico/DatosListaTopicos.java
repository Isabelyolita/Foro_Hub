package hub.foro.api.topico;

public record DatosListaTopicos(
        String titulo,
        String mensaje,
        String fechaCreacion

) {
    public DatosListaTopicos(Topico topico) {
        this(

                topico.getTitulo(),
                topico.getMensaje(),
                topico.getFechaCreacion());
    }
}
