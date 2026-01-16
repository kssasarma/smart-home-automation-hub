package com.kssasarma.observers;

import java.util.ArrayList;
import java.util.List;

import com.kssasarma.interfaces.Observer;

public class Sensor {

	private String id;
	private String type;
	private List<Observer> observers = new ArrayList<>();

	public Sensor(String id, String type) {
		this.id = id;
		this.type = type;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public List<Observer> getObservers() {
		return observers;
	}

	public void setObservers(List<Observer> observers) {
		this.observers = observers;
	}

	public void addObserver(Observer observer) {
		observers.add(observer);
	}

	public void removeObserver(Observer observer) {
		observers.remove(observer);
	}

	public void notifyObservers(String event) {
		for (Observer observer : observers) {
			observer.update(event);
		}
	}
}
