package com.kssasarma.commandImplementors;

import com.kssasarma.interfaces.Command;
import com.kssasarma.interfaces.Device;

public class TurnOffCommand implements Command {
	private Device device;

	public TurnOffCommand(Device device) {
		this.device = device;
	}

	@Override
	public void execute() {
		device.turnOn();
	}

	@Override
	public void undo() {
		device.turnOff();
	}

}
