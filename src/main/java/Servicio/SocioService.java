package Servicio;
import Modelo.Socio;
import Modelo.Membresia;
import Dao.MembresiaDAO;
import Dao.SocioDAO;
import Modelo.EstadoMembresia;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.Period;
import java.util.List;

public class SocioService {
    private  SocioDAO dao = new SocioDAO(); 
    public void MtRegistrarSocio(Socio socio) throws Exception{
        
        //No debe haver dos personas con el mismo documento
        if(dao.existeDocumento(socio.getDocumento())) {
            throw new Exception("Ya existe un socio con ese documento");
            
        }
        //debe ser mayor de 15 años
        int edad = Period.between(socio.getFechaNacimiento(),
                LocalDate.now()).getYears();
        
        if(edad < 15) {
        throw new Exception("El socio debe ser mayor a 15 años");
        }
        dao.insertar(socio);
    
    }
    
    //Socio con membresia 
    public List<Socio> MtListarSocioConMembresia() throws SQLException {
        SocioDAO socioDAO = new SocioDAO();  //para traer la lista de los socios
        MembresiaDAO membresiaDao = new MembresiaDAO(); //traer la membresia
        MembresiaService membresiaService = new MembresiaService();
        
        List<Socio> socios = socioDAO.MtListarSocio();
        for(Socio socio : socios) {
        Membresia membresia = membresiaDao.MtObtenerSocio(socio.getIdSocio());
        
        if(membresia != null) {
            EstadoMembresia estado = membresiaService.getEstado(membresia);
            socio.setEstadoMembresia(estado);
        }
       
        }
        return socios;
    }
    
    //Editar datos de socio
    public void MtEditarSocio(Socio so) throws SQLException {
         dao.MtEditarSocio(so);
        
    }
}
        
        
    
    

