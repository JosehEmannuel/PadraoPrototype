package prototype;

public class Documento implements Cloneable {

    private String titulo;
    private String conteudo;
    private Assinatura assinatura;

    public Documento(String titulo, String conteudo, Assinatura assinatura) {
        this.titulo = titulo;
        this.conteudo = conteudo;
        this.assinatura = assinatura;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getConteudo() {
        return conteudo;
    }

    public void setConteudo(String conteudo) {
        this.conteudo = conteudo;
    }

    public Assinatura getAssinatura() {
        return assinatura;
    }

    public void setAssinatura(Assinatura assinatura) {
        this.assinatura = assinatura;
    }

    @Override
    public Documento clone() {
        try {
            Documento clone = (Documento) super.clone();
            clone.assinatura = assinatura.clone();
            return clone;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public String toString() {
        return "Título: " + titulo +
                "\nConteúdo: " + conteudo +
                "\n" + assinatura;
    }
}