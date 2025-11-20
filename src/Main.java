import dominio.CPU;

public class Main {
    public static void main(String[] args) {
        // Me creo un procesador en blanco
        CPU cpu = new CPU();
        // ASigno valores
        cpu.setTipo("ADM");
        cpu.setVelocidad("a");
        cpu.setMemoriaCache("aa");
        cpu.setGeneracion("7");
        cpu.setNucleos("i7");

        // imprimo
        System.out.println(cpu.getTipo());
        System.out.println(cpu.getVelocidad());
        System.out.println(cpu.getMemoriaCache());
        System.out.println(cpu.getGeneracion());
        System.out.println(cpu.getNucleos());

        // Creo nueva plantilla
        CPU cpu2 = new CPU();
        cpu.setTipo("Intel");
        cpu.setVelocidad("b");
        cpu.setMemoriaCache("bb");
        cpu.setGeneracion("7");
        cpu.setNucleos("5");

        // imprimo
        System.out.println(cpu.getTipo());
        System.out.println(cpu.getVelocidad());
        System.out.println(cpu.getMemoriaCache());
        System.out.println(cpu.getGeneracion());
        System.out.println(cpu.getNucleos());

    }
}