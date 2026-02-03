package hn.uth;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/ServletNumeros")
public class ServletNumeros extends HttpServlet {
	private static final long serialVersionUID = 1L;

    public ServletNumeros() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.getWriter().append("Por favor, use el formulario para enviar datos.");
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 1. Configurar la salida
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		// 2. Obtener datos del formulario
		String listaStr = request.getParameter("listaNumeros");
		String operacion = request.getParameter("operacion");
		String resultado = "";

		try {
			// Convertir la entrada "1,2,3" en arreglo de números
			String[] partes = listaStr.split(",");
			int[] nums = new int[partes.length];
			for(int i = 0; i < partes.length; i++) {
				nums[i] = Integer.parseInt(partes[i].trim());
			}

			// 3. Lógica según la operación elegida
			if ("mayor".equals(operacion)) {
				// Evalúa los primeros 3 números según la tarea
				resultado = "El mayor es: " + Math.max(nums[0], Math.max(nums[1], nums[2]));
			} else if ("menor".equals(operacion)) {
				// Evalúa los primeros 3 números
				resultado = "El menor es: " + Math.min(nums[0], Math.min(nums[1], nums[2]));
			} else if ("moda".equals(operacion)) {
				// Valor que más se repite
				resultado = calcularModa(nums);
			}
		} catch (Exception e) {
			resultado = "Error: Asegúrese de ingresar números válidos separados por comas.";
		}

		// 4. Generar la respuesta HTML (Requisitos de la imagen)
		
		response.setContentType("text/html");
	    PrintWriter out1 = response.getWriter();

	    out1.println("<html>");
	    out1.println("<head>");
	    out1.println("<style>");
	    out1.println("body { font-family: 'Segoe UI', Tahoma, Geneva, sans-serif; background-color: #f4f7f6; padding: 40px; color: #2c3e50; }");
	    out1.println("h2 { color: #27ae60; margin-bottom: 5px; }"); 
	    out1.println("table { width: 80%; border-collapse: collapse; background: white; box-shadow: 0 4px 12px rgba(0,0,0,0.1); margin: 20px 0; border-radius: 8px; overflow: hidden; }");
	    out1.println("th, td { padding: 15px; border: 1px solid #eee; text-align: center; }");
	    out1.println("th { background-color: #27ae60; color: white; text-transform: uppercase; font-size: 0.9em; }");
	    out1.println("tr:nth-child(even) { background-color: #f9f9f9; }");
	    out1.println("tr:hover { background-color: #f1f1f1; }");
	    out1.println("a { display: inline-block; margin-top: 20px; text-decoration: none; color: #27ae60; font-weight: bold; border: 1px solid #27ae60; padding: 10px 20px; border-radius: 5px; transition: 0.3s; }");
	    out1.println("a:hover { background-color: #27ae60; color: white; }");
	    out1.println("</style>");
	    out1.println("</head>");

	    out1.println("<body>");
	    out1.println("<h2>Servlet Ejercicio 2: Eddy Josue Campos Ortiz</h2>");
	    out1.println("<h2>Cuenta: 202320010622</h2>");
	    out1.println("<h2>Servlet Ejercicio 2: Cesar Arana</h2>");
	    out1.println("<h2>Cuenta: 201630020056</h2>");
	    
	    out1.println("<p><b>Operación Realizada:</b> " + operacion.toUpperCase() + "</p>");
	    
	    out1.println("<table>");
	    out1.println("<thead>");
	    out1.println("<tr><th>Entrada (Números)</th><th>Respuesta (Resultado)</th></tr>");
	    out1.println("</thead>");
	    out1.println("<tbody>");
	    out1.println("<tr><td>" + listaStr + "</td><td>" + resultado + "</td></tr>");
	    out1.println("</tbody>");
	    out1.println("</table>");
	    
	    // Enlace al menú principal
	    out1.println("<a href='Menu.html'>← Volver al Menú Principal</a>");
	    out1.println("</body></html>");
	}
	// Método para encontrar el valor que más se repite
	private String calcularModa(int[] arreglo) {
		Map<Integer, Integer> conteo = new HashMap<>();
		for (int x : arreglo) conteo.put(x, conteo.getOrDefault(x, 0) + 1);
		
		int moda = arreglo[0];
		int maxRepeticiones = 0;
		for (Map.Entry<Integer, Integer> entry : conteo.entrySet()) {
			if (entry.getValue() > maxRepeticiones) {
				maxRepeticiones = entry.getValue();
				moda = entry.getKey();
			}
		}
		return "La moda es " + moda + " (aparece " + maxRepeticiones + " veces)";
	}
}