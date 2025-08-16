package Dao;

import Entity.WeatherData;
import Util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;


public class WeatherDao {//nje klase dao (data access object) sherben per te percaktuar cfare te dhenash dua te dergoj
//dhe cfare te dhenash duam te marrim


        //metoda per te ruajtur nje objekt te tipit weather data ne database

        public void saveWeatherData(WeatherData weatherData){
            Session session= HibernateUtil.getSession();

            //nje transaksion nje grup operacionesh qe duhet te perfundojne te gjitha me sukses
            //ose te mos behen fare,pra nese ndodh nje problem gjate transaksionit ose gjate ekzkutimit
            //atehere duhet te anullohet transaksioni
            //sigurojne konsistence dhe integritetin e te dhenave


            Transaction transaction= session.beginTransaction();
            session.persist(weatherData);//ruan objektin ne databaze,krijon nje rresht te ri ne tabele
            transaction.commit();//eshe hap i rendesishem sepse siguron qe ndryshimet ne database te ruhen
        }
}
