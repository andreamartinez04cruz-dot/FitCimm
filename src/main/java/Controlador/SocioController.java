package Controlador;

import Modelo.Socio;
import Servicio.SocioService;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.time.LocalDate;

@WebServlet("/SocioController")
public class SocioController extends HttpServlet {

    private SocioService service = new SocioService();

    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp) {

        String accion = req.getParameter("accion");

        if ("registrar".equals(accion)) {

            Socio socio = new Socio();

            socio.setDocumento(req.getParameter("documento"));
            socio.setNombres(req.getParameter("nombre"));
            socio.setApellidos(req.getParameter("apellido"));
            socio.setTelefono(req.getParameter("telefono"));
            socio.setCorreo(req.getParameter("correo"));
            socio.setFechaNacimiento(LocalDate.parse(req.getParameter("fechanacimiento")));

            try {
             service.MtRegistrarSocio(socio);

req.setAttribute("mensaje", "¡El socio se registró correctamente!");
req.getRequestDispatcher("RegistroSocio.jsp").forward(req, resp);
            } 
            catch (Exception e) {
                req.setAttribute("error", e.getMessage());

                try {
                    req.getRequestDispatcher("RegistroSocio.jsp").forward(req, resp);
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        }
    }
}