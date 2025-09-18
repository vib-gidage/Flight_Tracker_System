package com.tka.Flight.Tracker.System.Dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;


import com.tka.Flight.Tracker.System.Entity.Flight;

@Repository
public class FlightDao {
	
	@Autowired
	private SessionFactory sessionfactory;
	private Session session = null;
	List<Flight> flightlist = null;


	public List<Flight> getAllflights() {
		// TODO Auto-generated method stub
		try {
			session = sessionfactory.openSession();
			Transaction tx =  session.beginTransaction();
			flightlist = session.createQuery("from Flight",Flight.class).list();
			tx.commit();
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			if(session != null) {
				session.close();
			}
		}
		return flightlist;
	}


	public List<Flight> insertALLflights(List<Flight> flights) {
		// TODO Auto-generated method stub
		try {
			session = sessionfactory.openSession();
			Transaction tx = session.beginTransaction();
			for(Flight f : flights) {
				session.save(f);
			}
			tx.commit();
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			if(session != null) {
				session.close();
			}
		}
		return flights;
	}


	public List<Flight> getFlightsFromPune() {
		// TODO Auto-generated method stub
		try {
			Session session = sessionfactory.openSession();
			Transaction tx = session.beginTransaction();
			flightlist = session.createQuery("from Flight",Flight.class).list();
			tx.commit();
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			if(session != null) {
				session.close();
			}
		}
		return flightlist;
	}


	public List<Flight> deleteFlights(int id) {
		// TODO Auto-generated method stub
		try {
			Session session = sessionfactory.openSession();
			Transaction tx = session.beginTransaction();
			Flight flight = session.get(Flight.class, id);
			if(flight !=  null) {
				session.delete(flight);
				System.out.println("Flight cancelled successfully.");
			}else {
				System.out.println("Flight not cancelled. please check details again.");
			}
			tx.commit();
		}catch(Exception e) {
			e.printStackTrace();
		}finally{
			if(session != null) {
				session.close();
			}
		}
		return null;
	}


}







