package in.kit.wad.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import in.kit.wad.dao.UserDAO;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        UserDAO dao = new UserDAO();

        boolean result = dao.login(username, password);

        if (result) {

            HttpSession session = request.getSession();
            session.setAttribute("username", username);

            response.sendRedirect("WelcomeServlet");

        } else {

            response.setContentType("text/html");
            PrintWriter out = response.getWriter();

            out.println("<html><body>");
            out.println("<h2>Login</h2>");

            out.println("<p style='color:red;'>");
            out.println("Invalid username or password. Please try again.");
            out.println("</p>");

            out.println("<form action='LoginServlet' method='post'>");

            out.println("Username: <input type='text' name='username' required><br><br>");

            out.println("Password: <input type='password' name='password' required><br><br>");

            out.println("<input type='submit' value='Login'>");

            out.println("</form>");

            printFooter(out);

            out.println("</body></html>");
        }
    }

    private void printFooter(PrintWriter out) {
        out.println("<hr>");
        out.println("<p style='text-align:center;color:gray;'>");
        out.println("Register No: 721225ITDA15");
        out.println("<br>Server Time: " + new java.util.Date());
        out.println("</p>");
    }
}
