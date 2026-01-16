package com.kssasarma.implementors;

import com.kssasarma.interfaces.Device;

public class DoorLocks implements Device {

	String name;
	boolean isOn;
	String id;

	public DoorLocks(String name) {
		this.name = name;
		this.id = "DoorLock - " + name.hashCode();
	}

	@Override
	public void turnOn() {
		System.out.println("Door Locks are LOCKED");
	}

	@Override
	public void turnOff() {
		System.out.println("Door Locks are UNLOCKED");
	}

	@Override
	public void update(String eventType) {
		System.out.println("Door Locks received event: " + eventType);
		if (eventType.equals("SECURITY_ALERT")) {
			turnOn();
		} else if (eventType.equals("ALL_CLEAR")) {
			turnOff();
		}
	}

	@Override
	public boolean isOn() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public String getId() {
		// TODO Auto-generated method stub
		return null;
	}
}
