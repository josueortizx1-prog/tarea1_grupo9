package hn.uth;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class ServletBinarios
 */
@WebServlet("/ServletBinarios")
public class ServletBinarios extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ServletBinarios() {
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

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	   // variables de los parametros del form
		
	    String operacion = request.getParameter("operacion");
	    String valor = request.getParameter("valor");
	    String resultado = "";
	    String titulo = "";

	    try {
	        if ("binToDec".equals(operacion)) {
	            titulo = "Conversión de Binario a Decimal";
	            // Convierte String binario a entero decimal
	            resultado = String.valueOf(Integer.parseInt(valor, 2));
	        } else {
	            titulo = "Conversión de Decimal a Binario";
	            // Convierte entero decimal a String binario
	            resultado = Integer.toBinaryString(Integer.parseInt(valor));
	        }
	    } catch (NumberFormatException e) {
	        resultado = "Error: Entrada no válida";
	    }

	    // 2. Configurar la respuesta HTML
	    
	    response.setContentType("text/html");
	    PrintWriter out = response.getWriter();

	    out.println("<html>");
	    out.println("<head>");
	    out.println("<style>");
	    out.println("body { font-family: 'Segoe UI', Arial; background-color: #f4f7f6; padding: 40px; color: #2c3e50; }");
	    out.println("h2 { color: #2980b9; margin-bottom: 5px; }");
	    out.println("table { width: 60%; border-collapse: collapse; background: white; box-shadow: 0 4px 8px rgba(0,0,0,0.1); margin: 20px 0; }");
	    out.println("th, td { padding: 15px; border: 1px solid #ddd; text-align: center; }");
	    out.println("th { background-color: #3498db; color: white; }");
	    out.println("tr:nth-child(even) { background-color: #f9f9f9; }");
	    out.println("a { display: inline-block; margin-top: 20px; text-decoration: none; color: #3498db; font-weight: bold; }");
	    out.println("a:hover { text-decoration: underline; }");
	    out.println("</style>");
	    out.println("</head>");
	    
	    out.println("<body>");
	    out.println("<h2>Servlet: Ejercicio 1: Eddy Josue Campos Ortiz</h2>");
	    out.println("<h2>Cuenta: 202320010622</h2>");

	    out.println("<h2>Servlet Ejercicio 2: Cesar Arana</h2>");
	    out.println("<h2>Cuenta: 201630020056</h2>");
	    out.println("<hr>");
	    out.println("<p><b>Operación Realizada:</b> " + titulo + "</p>");

	    // REQUISITO: Tabla con Entrada y Respuesta
	    out.println("<table>");
	    out.println("<thead><tr><th>Entrada</th><th>Respuesta</th></tr></thead>");
	    out.println("<tbody><tr><td>" + valor + "</td><td>" + resultado + "</td></tr></tbody>");
	    out.println("</table>");

	    out.println("<a href='Menu.html'>← Volver al Menú Principal</a>");
	    out.println("</body></html>");
}
}