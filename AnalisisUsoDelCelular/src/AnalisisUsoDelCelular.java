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
        while (DIA <= 7){
            System.out.printf("Dia %d\n", DIA);
            System.out.println("Tiempo total de uso: ");
            tiempoT = tcl.nextDouble();
            System.out.println("Tiempo usado en actividades academicas: ");
            tiempoAc = tcl.nextDouble();
            if (tiempoT < 0 || tiempoAc < 0){
                System.out.println("Los tiempos ingresados no deben ser "
                        + "negativos, por favor intente de nuevo");
            } else if (tiempoT > 24){
                System.out.println("El tiempo total de uso no debe ser mayor a"
                        + " 24 horas, por favor intente de nuevo");
            } else if (tiempoAc > tiempoT){
                System.out.println("El tiempo usado en actividades academicas "
                        + "no debe ser mayor al tiempo total, por favor "
                        + "intente de nuevo");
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
                DIA ++;
            }
        }
        prom= totalSemana/7;
        if (totalSemana > 0){
            porcentajeAc= totalAc/totalSemana * 100;
            porcentajeRe= totalRe/totalSemana * 100;
        }
        System.out.println("\n===== RESULTADOS DE LA SEMANA =====");
        System.out.printf("1. Tiempo total de uso: %.2f horas\n",totalSemana);
        System.out.printf("2. Tiempo academico acumulado: %.2f horas\n",totalAc);
        System.out.printf("3. Tiempo recreativo acumulado: %.2f "
                + "horas\n",totalRe);
        System.out.printf("4. Promedio diario de uso: %.2f horas\n",prom);
        System.out.printf("5. Dias que supero la meta recreativa: %d dia\n"
                ,diasSuperados);
        System.out.printf("6. Porcentaje Academico: %.2f%% | Porcentaje "
                + "recreativo: %.2f%%\n",porcentajeAc,porcentajeRe);
        if (diasSuperados==0) {
            System.out.println("7. Valoracion general: Excelente, cumpliste "
                    + "tu meta todos los dias");
        }else if (diasSuperados <=3){
            System.out.println("7. Valoracion general: Aceptable, superaste "
                    + "la meta diaria algunos dias");
        }else{
            System.out.println("7. Valoracion general: Debes mejorar, superaste"
                    + " la meta la mayoria de los dias");
        }
    }
}
/**EVIDENCIA DEL RUN
 * run-single:
Por favor ingresar su nombre: Ana
Bienvenido/a Ana, hoy analizaremos tu tiempo en el dispositivo celular durante 
* 7 dias
Ingresar tu meta diaria expresada en horas de tu uso recreativo: 4
Dia 1
Tiempo total de uso: 
5
Tiempo usado en actividades academicas: 
8
El tiempo usado en actividades academicas no debe ser mayor al tiempo total, 
* por favor intente de nuevo
Dia 1
Tiempo total de uso: 
9
Tiempo usado en actividades academicas: 
5
Tu uso recreativo esta dentro del limite establecido
Dia 2
Tiempo total de uso: 
8
Tiempo usado en actividades academicas: 
4
Tu uso recreativo esta dentro del limite establecido
Dia 3
Tiempo total de uso: 
9
Tiempo usado en actividades academicas: 
4
Tu uso recreativo supera el limite establecido
Dia 4
Tiempo total de uso: 
7
Tiempo usado en actividades academicas: 
4
Tu uso recreativo esta dentro del limite establecido
Dia 5
Tiempo total de uso: 
10
Tiempo usado en actividades academicas: 
5
Tu uso recreativo supera el limite establecido
Dia 6
Tiempo total de uso: 
7
Tiempo usado en actividades academicas: 
5
Tu uso recreativo esta dentro del limite establecido
Dia 7
Tiempo total de uso: 
7
Tiempo usado en actividades academicas: 
4
Tu uso recreativo esta dentro del limite establecido

===== RESULTADOS DE LA SEMANA =====
1. Tiempo total de uso: 57,00 horas
2. Tiempo academico acumulado: 31,00 horas
3. Tiempo recreativo acumulado: 26,00 horas
4. Promedio diario de uso: 8,14 horas
5. Dias que supero la meta recreativa: 2 dia
6. Porcentaje Academico: 54,39% | Porcentaje recreativo: 45,61%
7. Valoracion general: Aceptable, superaste la meta diaria algunos dias
BUILD SUCCESSFUL (total time: 1 minute 7 seconds)
 */