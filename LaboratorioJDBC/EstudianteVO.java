public class EstudianteVO {

    private String documento;
    private String nombre;
    private int nota;

    public EstudianteVO() {
    }

    public EstudianteVO(String documento, String nombre, int nota) {

        this.documento = documento;
        this.nombre = nombre;
        this.nota = nota;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getNota() {
        return nota;
    }

    public void setNota(int nota) {
        this.nota = nota;
    }
}