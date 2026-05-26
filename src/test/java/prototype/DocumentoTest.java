package prototype;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DocumentoTest {

    @Test
    void deveClonarDocumento() {

        Assinatura assinatura = new Assinatura(
                "Carlos Silva",
                "Gerente"
        );

        Documento original = new Documento(
                "Contrato",
                "Conteúdo teste",
                assinatura
        );

        Documento clone = original.clone();

        assertNotNull(clone);
        assertNotSame(original, clone);
    }

    @Test
    void cloneDeveSerIndependenteDoOriginal() {

        Assinatura assinatura = new Assinatura(
                "Carlos Silva",
                "Gerente"
        );

        Documento original = new Documento(
                "Contrato",
                "Conteúdo teste",
                assinatura
        );

        Documento clone = original.clone();

        clone.setTitulo("Novo Contrato");
        clone.getAssinatura().setNomeResponsavel("Ana Souza");

        assertEquals("Contrato", original.getTitulo());
        assertEquals(
                "Carlos Silva",
                original.getAssinatura().getNomeResponsavel()
        );
    }

    @Test
    void deveRealizarDeepCopyDaAssinatura() {

        Assinatura assinatura = new Assinatura(
                "Carlos Silva",
                "Gerente"
        );

        Documento original = new Documento(
                "Contrato",
                "Conteúdo teste",
                assinatura
        );

        Documento clone = original.clone();

        assertNotSame(
                original.getAssinatura(),
                clone.getAssinatura()
        );
    }
}