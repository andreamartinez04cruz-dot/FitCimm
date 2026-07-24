package Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import Modelo.Socio;
import Util.Conexion;
import java.sql.Date;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
public class SocioDAO {
    //Registrar
    public void insertar(Socio s) throws SQLException { 
        String sql = "INSERT INTO socio (documento, nombres, apellidos, " 
                   + "telefono, correo, fecha_nacimiento, activo) " 
                   + "VALUES (?, ?, ?, ?, ?, ?, ?)"; 
        try (Connection con = Conexion.getConexion(); 
            PreparedStatement ps = con.prepareStatement(sql)) { 
            ps.setString(1, s.getDocumento()); 
            ps.setString(2, s.getNombres()); 
            ps.setString(3, s.getApellidos()); 
            ps.setString(4, s.getTelefono()); 
            ps.setString(5, s.getCorreo()); 
            ps.setDate(6, Date.valueOf(s.getFechaNacimiento())); 
            ps.setBoolean(7, s.isActivo()); 
            ps.executeUpdate(); 
        } 
    }
    // Listar
public List<Socio> MtListarSocio() throws SQLException {

    List<Socio> lista = new ArrayList<>();

    String consulta = "SELECT * FROM Socio";

    MembresiaDAO membresiaDAO = new MembresiaDAO();

    try(Connection cn = Conexion.getConexion();
        PreparedStatement ps = cn.prepareStatement(consulta)) {

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            Socio socio = new Socio();

            socio.setIdSocio(rs.getInt("idSocio"));
            socio.setDocumento(rs.getString("documento"));
            socio.setNombres(rs.getString("nombres"));
            socio.setApellidos(rs.getString("apellidos"));
            socio.setTelefono(rs.getString("telefono"));
            socio.setCorreo(rs.getString("correo"));
            socio.setFechaNacimiento(Date.valueOf("fechaNacimiento").toLocalDate());
            socio.setActivo(rs.getBoolean("activo"));

            lista.add(socio);
        }

    }

    return lista;
}         
   //RN-01 DOCUMEMTO
public boolean existeDocumento(String documento) throws SQLException {

    String consulta = "SELECT COUNT(*) FROM socio WHERE documento = ?";

    try (Connection cn = Conexion.getConexion();
         PreparedStatement ps = cn.prepareStatement(consulta)) {

        ps.setString(1, documento);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return rs.getInt(1) > 0;
        }
    }

    return false;
}
            
        
    
    
    //Consultar
    
    //Editar
public void MtEditarSocio(Socio so) throws SQLException {
    String sql = "UPDATE socio SET nombres = ?, apellidos = ?, telefono = ?, correo = ?, fecha_Nacimiento = ?, activo =? WHERE id_Socio = ?";
    
    try (Connection cn = Conexion.getConexion();
        PreparedStatement ps = cn.prepareStatement(sql)) {
        ps.setString(1, so.getNombres());
        ps.setString(2, so.getApellidos());
        ps.setString(3, so.getTelefono());
        ps.setString(4, so.getCorreo());
        ps.setDate(5,Date.valueOf( so.getFechaNacimiento()));
        ps.setBoolean(6, so.isActivo());
        ps.setInt(7, so.getIdSocio());
        
        ps.executeUpdate();
        
    
        
   
    }
    
}
    
    //Inactivar
    
    //Buscar
      
        
}
    

