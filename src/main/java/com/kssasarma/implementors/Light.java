package com.kssasarma.implementors;

import com.kssasarma.interfaces.Device;

public class Light implements Device {

	String name;
	boolean isOn;
	String id;

	public Light(String name) {
		this.name = name;
		this.id = "Light - " + name.hashCode();
	}

	@Override
	public void turnOn() {
		this.isOn = true;
		System.out.println("Light turned ON");

	}

	@Override
	public void turnOff() {
		this.isOn = false;
		System.out.println("Light turned OFF");

	}

	@Override
	public void update(String eventType) {
		if (!isOn && (eventType.equals("MOTION_DETECTED") || eventType.equals("NIGHT_TIME"))) {
			turnOn();
		} else if (isOn && (eventType.equals("NO_MOTION") || eventType.equals("DAY_TIME"))) {
			turnOff();
		}
	}

	@Override
	public boolean isOn() {
		return this.isOn;
	}

	@Override
	public String getId() {
		return this.id;
	}

}
