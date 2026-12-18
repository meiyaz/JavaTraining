package com.training.javaee;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Java EE Annotations Example
 * 
 * Topics:
 * 1. Lifecycle annotations (@PostConstruct, @PreDestroy)
 * 2. Web annotations (@WebServlet, @WebListener)
 * 3. Resource injection (@Resource)
 */
@WebServlet("/javaee-example")
public class JavaEEAnnotations extends HttpServlet {
    
    @PostConstruct
    public void init() {
        System.out.println("JavaEEAnnotations: PostConstruct - Initialization");
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.setContentType("text/html");
        
        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head><title>Java EE Example</title></head>");
        out.println("<body>");
        out.println("<h1>Java EE Annotations Demo</h1>");
        out.println("<ul>");
        out.println("<li>@WebServlet - Registers servlet without web.xml</li>");
        out.println("<li>@PostConstruct - Runs after object construction</li>");
        out.println("<li>@PreDestroy - Runs before object destruction</li>");
        out.println("<li>@Resource - Injects resources (DataSource, etc.)</li>");
        out.println("</ul>");
        out.println("</body>");
        out.println("</html>");
    }
    
    @PreDestroy
    public void cleanup() {
        System.out.println("JavaEEAnnotations: PreDestroy - Cleanup");
    }
}
