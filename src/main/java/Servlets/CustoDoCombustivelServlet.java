package Servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

import Models.Custo;

/**
 * Servlet implementation class CustoDoCombustivelServlet
 */
@WebServlet("/CustoDoCombustivelServlet")
public class CustoDoCombustivelServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public CustoDoCombustivelServlet() {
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
		request.setCharacterEncoding("UTF-8");
		response.setContentType("text/html;charset=UTF-8");
		
		double distancia = Double.parseDouble(request.getParameter("distancia"));
		double consumoMedio= Double.parseDouble(request.getParameter("consumoMedio"));
		double precoCombustivel= Double.parseDouble(request.getParameter("precoCombustivel"));
		PrintWriter out = response.getWriter();
		
		Custo c = new Custo(distancia, consumoMedio, precoCombustivel);
		
		double resultado = c.FormulaDoCusto();
		
		out.print("<head><meta charset=\"UTF-8\"></head>"
		        + "<div style=\"text-align: center;\">"
		        + "<h1>Resultado do o gasto de combustível: " + resultado + "</h1>"
		        + "</div>");
	}

}
