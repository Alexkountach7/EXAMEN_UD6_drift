package drift_spain_series;

public class Mecanico extends Participante{
    private Piloto piloto;

    public Mecanico(String nombre, String pais) {
        super(nombre, pais);
       this.piloto = piloto;

    }

    public void revisarVehiculo(){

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
    public void setPais(String pais) {
        super.setPais(pais);
    }

    @Override
    public void setNombre(String nombre) {
        super.setNombre(nombre);
    }

    public void setPiloto(Piloto piloto) {
        this.piloto = piloto;
    }

    public Piloto getPiloto() {
        return piloto;
    }

    @Override
    public String toString() {
        return "Mecanico{" +
                "piloto=" + piloto +
                '}';
    }
}
