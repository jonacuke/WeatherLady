package Util;

import Entity.Location;
import Entity.WeatherData;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {
    //eshte nje objekt qe krijon dhe menaxhon sesionet ne hibernate
    //session eshte nje lidhje me bazen e te dhenave dhe perdoret per te realizuar operacione si
    //save,update,delete,search
    //kur jane statike jane variabla klase nuk eshte nevoja per te krijuar objekte

    private static SessionFactory sessionFactory;
    //ky blloku static ekzekutohet vetem 1 here kur inicializohet hibernate
    static {
        try{
            //thirrjen e metodes configure()per te lexuar file-in hibernate.cfg.xml, i cili permban te gjitha
            // konfigurimet e hibernate
            sessionFactory=new Configuration().configure("hibernate.cfg.xml")
                    .addAnnotatedClass(Location.class)
                    .addAnnotatedClass(WeatherData.class)
                    //keto shtojne klasat qe kane anotation si @Entity ose @Table
                    .buildSessionFactory();
        } catch (Throwable e) {
            throw new ExceptionInInitializerError(e);
        }
    }
    //hapja e nje sesioni te ri
    public static Session getSession(){
        return sessionFactory.openSession();
    }
    //mbyllja
    public static void shutdown(){
        sessionFactory.close();
    }
}
