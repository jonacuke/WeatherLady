package Dao;

import Entity.WeatherData;
import Util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;


public class WeatherDao {//nje klase dao (data access object) sherben per te percaktuar cfare te dhenash dua te dergoj
//dhe cfare te dhenash duam te marrim


    //metoda per te ruajtur nje objekt te tipit weather data ne database

    public void saveWeatherData(WeatherData weatherData) {
        Session session = HibernateUtil.getSession();


    //nje transaksion nje grup operacionesh qe duhet te perfundojne te gjitha me sukses
    //ose te mos behen fare,pra nese ndodh nje problem gjate transaksionit ose gjate ekzkutimit
    //atehere duhet te anullohet transaksioni
    //sigurojne konsistence dhe integritetin e te dhenave


    Transaction transaction = session.beginTransaction();
            session.persist(weatherData);//ruan objektin ne databaze,krijon nje rresht te ri ne tabele
            transaction.commit();
}//eshe hap i rendesishem sepse siguron qe ndryshimet ne database te ruhen
            // Metode qe merr te dhenat e motit per nje qytet dhe vend
            public List<WeatherData> getWeatherDataByLocation(String city,String country){
                Session session=HibernateUtil.getSession();
                Transaction transaction= session.beginTransaction();

                //query per te marre te dhenat e motit per qytetin dhe vendin qe kemi vendosur
                // Kjo metode ekzekuton nje HQL(Hibernate Query Language)

                String hql="FROM WeatherData wd WHERE wd.location.city=:city AND wd.location.country";
                //krijo nje query qe eshte bazuar ne kete HQL dhe ekzekuton entitetin WeatherData

                Query<WeatherData> query=session.createQuery(hql,WeatherData.class);
                query.setParameter("city",city);
                query.setParameter("country",country);

                List<WeatherData> weatherDataList=query.list();//kthimi ne liste i te dhenave
                transaction.commit();
                return weatherDataList;
            }


        }

