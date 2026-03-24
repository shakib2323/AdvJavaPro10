package com.pack1;

import javax.servlet.ServletContextAttributeEvent;
import javax.servlet.ServletContextAttributeListener;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;
//@WebListener
public class ContextListener implements ServletContextListener,ServletContextAttributeListener
{
    @Override
	public void contextInitialized(ServletContextEvent sce)
	{
		System.out.println("Context Object Created");
		System.out.println("Application deployed into : "+sce.getServletContext().getServerInfo());
	}
    @Override
    public void contextDestroyed(ServletContextEvent sce) {
    	System.out.println("Context Object destroyed");
    }
    @Override
    public void attributeAdded(ServletContextAttributeEvent scae)
    {
    	System.out.println("Attribute added to the context object: ==> "+scae.getName());
    }
    @Override
    public void attributeRemoved(ServletContextAttributeEvent scae )
    {
    	System.out.println("Attribute removed from the context object");
    }
}
