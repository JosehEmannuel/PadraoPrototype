package prototype;

public class Main {

    public static void main(String[] args) {

        Assinatura assinatura = new Assinatura(
                "Carlos Silva",
                "Gerente"
        );

        Documento documentoOriginal = new Documento(
                "Contrato de Serviço",
                "Prestação de suporte técnico",
                assinatura
        );

        Documento documentoClone = documentoOriginal.clone();

        documentoClone.setTitulo("Contrato de Serviço - Filial");
        documentoClone.getAssinatura().setNomeResponsavel("Ana Souza");
        documentoClone.getAssinatura().setCargo("Supervisora");

        System.out.println("=== DOCUMENTO ORIGINAL ===");
        System.out.println(documentoOriginal);

        System.out.println("\n=== DOCUMENTO CLONADO ===");
        System.out.println(documentoClone);
    }
}