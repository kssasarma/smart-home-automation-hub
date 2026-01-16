package com.kssasarma.implementors;

import com.kssasarma.interfaces.Device;

public class Fan implements Device {

	String name;
	String id;
	boolean isOn = false;

	public Fan(String name) {
		this.name = name;
		this.id = "Fan - " + name.hashCode();
	}

	@Override
	public void turnOn() {
		this.isOn = true;
		System.out.println("Fan turned ON");

	}

	@Override
	public void turnOff() {
		this.isOn = false;
		System.out.println("Fan turned OFF");

	}

	@Override
	public void update(String eventType) {
		// The fan is not turned on, turn it on for motion detected or high temperature
		if (!isOn && (eventType.equals("MOTION_DETECTED") || eventType.equals("HIGH_TEMPERATURE"))) {
			turnOn();
		} else if
		// The fan is turned on, turn it off for no motion detected
		(eventType.equals("NO_MOTION")) {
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
