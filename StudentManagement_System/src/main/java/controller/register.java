package controller;

import java.io.IOException;
import java.io.PrintWriter;

import entity.student;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.studentService;

@WebServlet("/register")
public class register extends HttpServlet {
@Override
protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	System.out.println("register class tiggerd");
	
	int id=Integer.parseInt(req.getParameter("id"));
	String name=req.getParameter("name");
	int age=Integer.parseInt(req.getParameter("age"));
	String gender=req.getParameter("gender"); 

	
	
student st1=new student(id, name, age,gender );
st1.setId(id);
st1.setAge(age);
st1.setName(name);
st1.setGender(gender);


studentService service=new studentService();
	
int res=service.save(st1);
if(res!=0)
{
	RequestDispatcher dispatcher=req.getRequestDispatcher("welcome.html");
	dispatcher.forward(req, resp);
}
else  
{
	PrintWriter pr=resp.getWriter();
	pr.print("<h1> DATA NOT SAVED</h1>");
}
}
}  