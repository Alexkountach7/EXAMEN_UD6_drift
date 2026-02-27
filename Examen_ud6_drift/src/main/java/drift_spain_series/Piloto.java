package drift_spain_series;

public class Piloto extends Participante{
    private String marca;
    private EstadoCoche estadocoche;
    private int puntuacion;

    public Piloto(String nombre, String pais, String marca, EstadoCoche estado) {
        super(nombre, pais);
        this.marca = marca;
        this.estadocoche= EstadoCoche.PENDIENTE;
        this.puntuacion = 0;
    }





    public Inscripcion inscribirse() {

    }

    public void pagarInscripcion(Inscripcion inscripcion){
System.out.println("el piloto ha pagado la inscripcion");

    }


    @Override
    public String getNombre() {
        return super.getNombre();
    }

    @Override
    public void setPais(String pais) {
        super.setPais(pais);
    }

    @Override
    public void setNombre(String nombre) {
        super.setNombre(nombre);
    }

    @Override
    public String getPais() {
        return super.getPais();
    }

    public String getMarca() {
        return marca;
    }

    public int getPuntuacion() {
        return puntuacion;
    }

    public void setEstadocoche(EstadoCoche estadocoche) {
        this.estadocoche = estadocoche;
    }

    public EstadoCoche getEstadocoche() {
        return estadocoche;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setPuntuacion(int puntuacion) {
        this.puntuacion = puntuacion;
    }

    @Override
    public String toString() {
        return "Piloto{" +
                "marca='" + marca + '\'' +
                ", estadocoche=" + estadocoche +
                ", puntuacion=" + puntuacion +
                '}';
    }
}
