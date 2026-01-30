/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.clienteweb2;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 *
 * @author mvdo2
 */
@WebServlet(urlPatterns = {"/grapa", "/cli"})
public class ClienteServlet_Matheus extends HttpServlet{

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("Chamou o Servlet Matheus");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("Chamou Post");
        resp.setCharacterEncoding("UTF-8");
        resp.getWriter().print("Chamada ao método Post Chegou no servidor");
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("Chamou doPut");
        resp.setCharacterEncoding("UTF-8");
        resp.getWriter().print("Chamada ao método Put Chegou no servidor");
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("Chamou doDelete");
        resp.setCharacterEncoding("UTF-8");
        resp.getWriter().print("Chamada ao método Delete Chegou no servidor");
    }
    
    
    
    
    
}
