import java.util.Scanner;
public class AnalisisUsoDelCelular {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String nombre;
        double tiempoT, tiempoAc, metaD, tiempoRe, prom;
        double totalSemana = 0, totalAc = 0, totalRe = 0, porcentajeAc = 0,
                porcentajeRe = 0;
        int DIA = 1, diasSuperados = 0;
        System.out.print("Por favor ingresar su nombre: ");
        nombre = tcl.next();
        System.out.println("Bienvenido/a "+nombre+", hoy analizaremos tu tiempo"
                + " en el dispositivo celular durante 7 dias");
        System.out.print("Ingresar tu meta diaria expresada en horas de tu"
                + " uso recreativo: ");
        metaD = tcl.nextDouble();
        while (metaD < 0 || metaD > 24){
            System.out.println("La meta diaria debe estar entre 0 a 24, por"
                    + " favor intente de nuevo");
            metaD = tcl.nextDouble();
        }
        while (DIA < 7){
            System.out.printf("Dia %d\n", DIA);
            System.out.println("Tiempo total de uso: ");
            tiempoT = tcl.nextDouble();
            System.out.println("Tiempo usado en actividades academicas: ");
            tiempoAc = tcl.nextDouble();
            if (tiempoT < 0 || tiempoAc < 0){
                System.out.println("Los tiempos ingresados no deben ser "
                        + "negativos, por favor intente denuevo");
            } else if (tiempoT > 24){
                System.out.println("El tiempo total de uso no debe ser mayor a"
                        + "24 horas, por favor intente denuevo");
            } else if (tiempoAc > tiempoT){
                System.out.println("El tiempo usado en actividades academicas "
                        + "no debe ser mayor al tiempo total, por favor "
                        + "intente denuevo");
            } else {
                tiempoRe = tiempoT - tiempoAc;
                totalSemana = totalSemana + tiempoT;
                totalAc = totalAc + tiempoAc;
                totalRe = totalRe + tiempoRe;
                if (tiempoRe <= metaD){
                    System.out.println("Tu uso recreativo esta dentro del "
                            + "limite establecido");
                }else {
                    System.out.println("Tu uso recreativo supera el limite "
                            + "establecido");
                    diasSuperados = diasSuperados + 1;
                }
                DIA = DIA + 1;
            }
        }
    }
}