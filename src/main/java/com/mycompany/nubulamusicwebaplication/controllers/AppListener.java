package com.mycompany.nubulamusicwebaplication.controllers;

//@author SAUL ISAAC APODACA BALDENEGRO 00000252020

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

/**
 * Para que tomcat lo identifique se usa esa etiqueta
 * @author saula
 */
@WebListener
public class AppListener implements ServletContextListener{

    /**
     * Todo lo que se quiere ejecutar cuando inicie la aplicacion
     * @param sce 
     */
    @Override
    public void contextInitialized(ServletContextEvent sce){
        ServletContext app = sce.getServletContext();
        
        app.setAttribute("appname", "Nebula Music PRUEBA");
    }
    
    @Override
    public void contextDestroyed(ServletContextEvent sce){
        //todo el codigo que se quisiera ejecutar una vez que se detenga la aplicacion
    }
}
