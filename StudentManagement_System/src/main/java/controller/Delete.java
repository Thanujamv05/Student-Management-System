package controller;
import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.studentService;

@WebServlet("/delete")
public class Delete extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
		String ids=req.getParameter("id");
		  int id=Integer.parseInt(ids);	
		  
		 studentService service=new studentService();
		  int res=service.delete(id);
		  if (res!=0) {
			RequestDispatcher rsdp=req.getRequestDispatcher("welcome.html");
			rsdp.include(req, resp);
		}
	}
}