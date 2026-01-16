package com.kssasarma.factory;

import com.kssasarma.implementors.DoorLocks;
import com.kssasarma.implementors.Fan;
import com.kssasarma.implementors.Light;
import com.kssasarma.interfaces.Device;

public class DeviceFactory {

	public static Device createDevice(String type, String name) {
		switch (type.toLowerCase()) {
		case "light":
			System.out.println("Creating Light Device: " + name);
			return new Light(name);
		case "fan":
			System.out.println("Creating Fan Device: " + name);
			return new Fan(name);
		case "doorlock":
			System.out.println("Creating Door Locks Device: " + name);
			return new DoorLocks(name);
		default:
			System.out.println("Invalid device type: " + type);
			return null;
		}

	}

}
