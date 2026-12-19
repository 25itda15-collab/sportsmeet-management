package in.kit.wad.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import in.kit.wad.model.User;
import in.kit.wad.dao.UserDAO;

@WebServlet("/SignupServlet")
public class SignupServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String email = request.getParameter("email");

        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setEmail(email);

        UserDAO dao = new UserDAO();
        boolean result = dao.register(user);

        out.println("<html><body>");
        out.println("<h2>Sports Meet Registration</h2>");

        if (result) {
            out.println("<h3>Sign-up successful!</h3>");
            out.println("<a href='login.html'>Login Here</a>");
        } else {
            out.println("<h3>Username already exists</h3>");
            out.println("<a href='signup.html'>Try Again</a>");
        }

        printFooter(out);

        out.println("</body></html>");
    }

    private void printFooter(PrintWriter out) {
        out.println("<hr>");
        out.println("<p style='text-align:center;color:gray;'>");
        out.println("Register No: 721225ITDA15");
        out.println("<br>Server Time: " + new java.util.Date());
        out.println("</p>");
    }
}
