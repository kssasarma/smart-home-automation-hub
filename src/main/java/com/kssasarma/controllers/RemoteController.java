package com.kssasarma.controllers;

import java.util.Stack;

import com.kssasarma.interfaces.Command;

public class RemoteController {

	private Command[] slots;

	private Stack<Command> commandHistory;

	public RemoteController() {
		slots = new Command[7]; // Assuming 7 slots for commands
		commandHistory = new Stack<>();
		System.out.println("Remote Controller initialized with " + slots.length + " slots.");
	}

	public void setCommand(int slot, Command command) {
		slots[slot] = command;
	}

	public void pressButton(int slot) {
		if (slots[slot] != null) {
			slots[slot].execute();
			commandHistory.push(slots[slot]);
		}
	}

	public void pressUndo() {
		if (!commandHistory.isEmpty()) {
			Command lastCommand = commandHistory.pop();
			lastCommand.undo();
		}
	}
}