import java.util.Scanner;

public class CornejoFloresBillyJoshuaEjercicio2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Leer horas semanales permitidas
        System.out.print("Ingrese las horas semanales permitidas: ");
        String horasSemanalesPermitidasStr = scanner.nextLine();

        // Cambiar horas semanales permitidas a minutos
        int horasSemanalesPermitidas = convertirAminutos(horasSemanalesPermitidasStr);

        // Array para almacenar las horas de cada día de la semana
        int[] horasDiaSemana = new int[7];

        // Leer las horas de cada día de la semana
        for (int i = 0; i < 7; i++) {
            System.out.print("Ingrese las horas para el día " + (i + 1) + " (deje en blanco si no se visualizó nada): ");
            String horasDiaStr = scanner.nextLine();
            if (!horasDiaStr.isEmpty()) {
                horasDiaSemana[i] = convertirAminutos(horasDiaStr);
            }
        }

        // Calcular las horas totales y restantes
        int horasTotales = calcularHorasTotales(horasDiaSemana);
        int minutosRestantes = calcularMinutosRestantes(horasSemanalesPermitidas, horasTotales);

        // Convertir minutos restantes a horas y minutos
        int horasRestantes = minutosRestantes / 60;
        int minutosRestantesFinal = minutosRestantes % 60;

        // Mostrar el resultado
        if (horasRestantes >= 0) {
            System.out.println("Horas de visualización restantes: " + horasRestantes + " horas y " + minutosRestantesFinal + " minutos.");
        } else {
            System.out.println("LÍMITE SUPERADO POR " + Math.abs(horasRestantes) + " horas. ¡John castigado!");
        }

        scanner.close();
    }

    // Instancia para pasar horas de formato hh:mm a minutos
    public static int convertirAminutos(String horasStr) {
        String[] partes = horasStr.split(":");
        int horas = Integer.parseInt(partes[0]);
        int minutos = Integer.parseInt(partes[1]);
        return horas * 60 + minutos;
    }

    // Instancia para calcular las horas totales
    public static int calcularHorasTotales(int[] horasDiaSemana) {
        int horasTotales = 0;
        for (int horas : horasDiaSemana) {
            horasTotales += horas;
        }
        return horasTotales;
    }

    // Instancia para calcular los minutos restantes
    public static int calcularMinutosRestantes(int horasSemanalesPermitidas, int horasTotales) {
        return horasSemanalesPermitidas - horasTotales;
    }
}
