package com.kssasarma;

import com.kssasarma.commandImplementors.TurnOffCommand;
import com.kssasarma.commandImplementors.TurnOnCommand;
import com.kssasarma.controllers.RemoteController;
import com.kssasarma.factory.DeviceFactory;
import com.kssasarma.interfaces.Command;
import com.kssasarma.interfaces.Device;
import com.kssasarma.observers.Sensor;

public class SmartHomeAutomationHubApplication {

	public static void main(String[] args) {
		System.out.println("--- 1. Factory: Creating Devices ---");
		Device livingRoomLight = DeviceFactory.createDevice("light", "Living Room");
		Device bedroomFan = DeviceFactory.createDevice("fan", "Bedroom");

		System.out.println("\n--- 2. Command: Programming Remote ---");
		RemoteController remote = new RemoteController();

		Command lightOn = new TurnOnCommand(livingRoomLight);
		Command lightOff = new TurnOffCommand(livingRoomLight);
		Command fanOn = new TurnOnCommand(bedroomFan);

		remote.setCommand(0, lightOn); // Button 0 turns light ON
		remote.setCommand(1, lightOff); // Button 1 turns light OFF
		remote.setCommand(2, fanOn); // Button 2 turns fan ON

		System.out.println("\n--- 3. Execution: Using Remote ---");
		remote.pressButton(0); // Light ON
		remote.pressButton(2); // Fan ON

		System.out.println("\n--- 4. Undo Operation ---");
		remote.pressUndo(); // Should turn Fan OFF
		remote.pressUndo(); // Should turn Light OFF

		System.out.println("\n--- 5. Observer: Automation ---");
		Sensor motionSensor = new Sensor("Front Door", "Motion");

		// Connect sensor to light
		motionSensor.addObserver(livingRoomLight);

		// Simulate Event
		motionSensor.notifyObservers("MOTION_DETECTED");
	}

}
