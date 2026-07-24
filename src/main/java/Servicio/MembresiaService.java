
package Servicio;

import Modelo.EstadoMembresia;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import Modelo.Membresia;


public class MembresiaService {
     //ESTADO DE LA MEMBRESIA RN-04
    
    public EstadoMembresia getEstado(Membresia m) { // esta clase va a sevolver un estado membresia
        LocalDate Hoy = LocalDate.now(); // guardamos la fecha actual
        if(m.getFechaFin().isBefore((Hoy))) { //condicio para saber si la fecha fin de la membresia ya paso
          return EstadoMembresia.VENCIDAS; //devuelve el resultado
        }
          long diasRestantes = ChronoUnit.DAYS.between(Hoy, m.getFechaFin()); //ChronoUnit.DAYS para medir el tiempo en dias
          if(diasRestantes <= 5) {
              return EstadoMembresia.POR_VENCER;
          }
          return EstadoMembresia.VIGENTE;
        
    }

 
}
