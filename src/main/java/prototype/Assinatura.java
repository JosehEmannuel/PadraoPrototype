package prototype;

public class Assinatura implements Cloneable {

    private String nomeResponsavel;
    private String cargo;

    public Assinatura(String nomeResponsavel, String cargo) {
        this.nomeResponsavel = nomeResponsavel;
        this.cargo = cargo;
    }

    public String getNomeResponsavel() {
        return nomeResponsavel;
    }

    public void setNomeResponsavel(String nomeResponsavel) {
        this.nomeResponsavel = nomeResponsavel;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    @Override
    public Assinatura clone() {
        try {
            return (Assinatura) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public String toString() {
        return "Responsável: " + nomeResponsavel +
                "\nCargo: " + cargo;
    }
}