package com.kssasarma.interfaces;

public interface Device extends Observer {
	public void turnOn();

	public void turnOff();

	boolean isOn();

	String getId();
}
