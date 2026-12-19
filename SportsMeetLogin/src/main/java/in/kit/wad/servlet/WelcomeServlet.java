package in.kit.wad.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import in.kit.wad.dao.UserDAO;
import in.kit.wad.model.User;

@WebServlet("/WelcomeServlet")
public class WelcomeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);

        if (session == null ||
                session.getAttribute("username") == null) {

            response.sendRedirect("login.html");
            return;
        }

        String username = (String) session.getAttribute("username");

        UserDAO dao = new UserDAO();

        List<User> users = dao.getAllUsers();

        out.println("<html><body>");

        out.println("<h2>Welcome, " + username + "!</h2>");

        out.println("<h3 style='color:green;'>Login successful!</h3>");

        out.println("<h3>Registered Users</h3>");

        out.println("<table border='1' cellpadding='8'>");

        out.println("<tr>");
        out.println("<th>ID</th>");
        out.println("<th>Username</th>");
        out.println("<th>Email</th>");
        out.println("</tr>");

        for (User u : users) {

            out.println("<tr>");

            out.println("<td>" + u.getId() + "</td>");
            out.println("<td>" + u.getUsername() + "</td>");
            out.println("<td>" + u.getEmail() + "</td>");

            out.println("</tr>");
        }

        out.println("</table>");

        out.println("<br><a href='LogoutServlet'>Logout</a>");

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
