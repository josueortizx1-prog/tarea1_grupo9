package hn.uth;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class ServletHipotenusa
 */
@WebServlet("/ServletHipotenusa")
public class ServletHipotenusa extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ServletHipotenusa() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		double a = Double.parseDouble(request.getParameter("ladoA"));
		double b = Double.parseDouble(request.getParameter("ladoB"));
		double c = Math.sqrt(Math.pow(a, 2) + Math.pow(b, 2));

		response.setContentType("text/html");
	    PrintWriter out = response.getWriter();

	    out.println("<html>");
	    out.println("<head>");
	    out.println("<style>");
	    
	    out.println("body { font-family: 'Segoe UI', Tahoma, Geneva, sans-serif; background-color: #f4f7f6; padding: 40px; color: #2c3e50; }");
	    out.println("h2 { color: #e67e22; margin-bottom: 5px; }"); 
	    out.println("table { width: 60%; border-collapse: collapse; background: white; box-shadow: 0 4px 12px rgba(0,0,0,0.1); margin: 20px 0; border-radius: 8px; overflow: hidden; }");
	    out.println("th, td { padding: 15px; border: 1px solid #eee; text-align: center; }");
	    out.println("th { background-color: #e67e22; color: white; text-transform: uppercase; }");
	    out.println("tr:nth-child(even) { background-color: #f9f9f9; }");
	    out.println("a { display: inline-block; margin-top: 20px; text-decoration: none; color: #e67e22; font-weight: bold; border: 1px solid #e67e22; padding: 10px 20px; border-radius: 5px; transition: 0.3s; }");
	    out.println("a:hover { background-color: #e67e22; color: white; }");
	    out.println("</style>");
	    out.println("</head>");

	    out.println("<body>");
	    
	    out.println("<h2>Servlet Ejercicio 3: Eddy Josue Campos Ortiz</h2>");
	    out.println("<h2>Cuenta: 202320010622</h2>");

	    out.println("<h2>Servlet Ejercicio 2: Cesar Arana</h2>");
	    out.println("<h2>Cuenta: 201630020056</h2>");
	    out.println("<p><b>Operación Realizada:</b> Cálculo de Hipotenusa (Teorema de Pitágoras)</p>");

	    out.println("<table>");
	    out.println("<thead><tr><th>Entrada (Catetos)</th><th>Respuesta (Hipotenusa)</th></tr></thead>");
	    out.println("<tbody><tr><td>Lado A: " + a + "<br>Lado B: " + b + "</td>");
	    out.println("<td><b>" + String.format("%.2f", c) + "</b></td></tr></tbody>");
	    out.println("</table>");

	    out.println("<a href='Menu.html'>← Volver al Menú Principal</a>");
	    out.println("</body></html>");
	}
}
