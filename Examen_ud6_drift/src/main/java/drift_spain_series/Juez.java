package drift_spain_series;

public class Juez extends Participante implements AccionesCarrera{
    public Juez(String nombre, String pais) {
        super(nombre, pais);
    }

    public void validarCocheApto(Piloto piloto){

    }

    @Override
    public String getNombre() {
        return super.getNombre();
    }

    @Override
    public String getPais() {
        return super.getPais();
    }

    @Override
    public void setNombre(String nombre) {
        super.setNombre(nombre);
    }

    @Override
    public void setPais(String pais) {
        super.setPais(pais);
    }

    @Override
    public String toString() {
        return super.toString();
    }

    @Override
    public void validarInscripciones(Inscripcion inscripcion) {

    }

    @Override
    public void darSalida() {

    }

    @Override
    public void puntuar(Piloto piloto) {

    }
}
