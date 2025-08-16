public class Main {
    public static void main(String[] args) {

        UsuarioSistema usuario = new UsuarioSistema(
                1, "admin@medialabs.com", "Juan Pérez", "Guatemala", "5555-5555", "Administrador"
        );

        Paciente paciente = new Paciente(
                "1234567890101", "Ana López", "Zona 10", "ana@mail.com"
        );

        Diagnostico diagnostico = new Diagnostico(
                "DX001", "Diabetes Tipo II", "Crónico", "2025-08-16"
        );

        Enfermedad enfermedad = new Enfermedad(
                "ENF001", "Enfermedad metabólica crónica", "Sed, cansancio, pérdida de peso"
        );

        System.out.println("=== Usuario ===");
        System.out.println("Nombre: " + usuario.getNombre());
        System.out.println("Rol: " + usuario.getRol());

        System.out.println("\n=== Paciente ===");
        System.out.println("Nombre: " + paciente.getNombre());
        System.out.println("Correo: " + paciente.getCorreo());

        System.out.println("\n=== Diagnóstico ===");
        System.out.println("Código: " + diagnostico.getCodigoDiagnostico());
        System.out.println("Nombre: " + diagnostico.getNombreDiagnostico());

        System.out.println("\n=== Enfermedad ===");
        System.out.println("Código: " + enfermedad.getCodigoEnfermedad());
        System.out.println("Síntomas: " + enfermedad.getSintomas());
    }
}
