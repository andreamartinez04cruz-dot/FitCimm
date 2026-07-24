package Dao;
import Modelo.Membresia;
import java.sql.Connection;
import Util.Conexion;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;


public class MembresiaDAO {
    public Membresia MtObtenerSocio(int idSocio) throws SQLException {
        Membresia membresia = null;
        
        String consulta = "SELECT * FROM membresia WHERE id_Socio = ?";
        
        try(Connection cn = Conexion.getConexion();
            PreparedStatement ps = cn.prepareStatement(consulta)) {
            ps.setInt(1, idSocio);
            
            ResultSet rs = ps.executeQuery();
            if(rs.next()) {
                Membresia m= new Membresia();
                m.setIdMenbresia(rs.getInt("idMembresia"));
                m.setIdSocio(rs.getInt("idSocio"));
                m.setIdPlan(rs.getInt("idPlan"));
                m.setFechaInicio(rs.getDate("fechaInicio").toLocalDate());
                m.setFechaInicio(rs.getDate("fechaInicio").toLocalDate());
                m.setFechaFin(rs.getDate("fechaFin").toLocalDate());
            }
        }
        return membresia;
    }
    // Historial de membresias por soci
    
   // public List<Membresia> MtHistorialMembresia(int idSocio) {
    //    String sql = "SELECT * FROM membresia WHERE id_Socio = ? ORDER BY fecha_Inicio DESC";
        
        
        
    //}
}
